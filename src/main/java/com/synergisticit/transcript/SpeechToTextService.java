package com.synergisticit.transcript;

import org.springframework.web.multipart.MultipartFile;

public interface SpeechToTextService {
	
    String transcribe(MultipartFile audio);
}
