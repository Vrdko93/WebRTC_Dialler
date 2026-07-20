package com.synergisticit.analytics;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class AiAnalysisService {

    private final OpenAiClient openAiClient;

    public AnalysisResult analyze(String transcript) {

        String prompt = """
            Analyze the following call transcript.

            Return ONLY valid JSON.
            
            Do NOT include markdown.
			Do NOT use ```json.
			Do NOT include explanations.
			
			Return exactly:

            {
              "greetingDetected": true,
              "intent": "SUPPORT",
              "confidence": 0.95,
              "summary": "The customer called about a duplicate charge and the agent initiated a refund request.",
              "nextBestAction": "Send a confirmation email after processing the refund request."
            }

            Possible intents:
            SUPPORT
            BILLING
            SALES
            TECHNICAL
            GENERAL

            Transcript:
            %s
            """.formatted(transcript);

        String response = openAiClient.chat(prompt);

        return parseResponse(response);
    }

    private AnalysisResult parseResponse(String json) {

        try {
            ObjectMapper mapper = new ObjectMapper();

            return mapper.readValue(json, AnalysisResult.class);

        } catch (Exception ex) {

            throw new RuntimeException("Failed to parse AI response", ex);
        }
    }
}
