package com.synergisticit.transcript;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class OpenAiSpeechToTextService implements SpeechToTextService {

    @Value("${openai.api.key}")
    private String apiKey;

    @Value("${openai.stt.url}")
    private String url;

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public String transcribe(MultipartFile audio) {

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(apiKey);
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);

            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();

            body.add("file", new ByteArrayResource(audio.getBytes()) {
            	
                @Override
                public String getFilename() {
                	
                    return audio.getOriginalFilename();
                }
            });

            body.add("model", "whisper-1"); 

            HttpEntity<MultiValueMap<String, Object>> request = new HttpEntity<>(body, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response.getBody());

            return root.path("text").toString().replace("\"", "");

        } catch (Exception e) {
        	
            throw new RuntimeException("STT failed", e);
        }
    }
}
