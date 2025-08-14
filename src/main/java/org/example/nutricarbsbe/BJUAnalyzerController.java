// BJUAnalyzerController.java

package org.example.nutricarbsbe;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;

import java.io.IOException;

@RestController
@RequestMapping("/api")
public class BJUAnalyzerController {

    private final RestTemplate restTemplate = new RestTemplate();

    @PostMapping(value = "/analyze", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> analyze(@RequestParam("file") MultipartFile file) throws IOException {
        byte[] imageBytes = file.getBytes();

        // Replace with real API endpoint and key
        String apiUrl = "https://api.logmeal.es/v2/image/recognition/complete";
        String apiKey = "Bearer YOUR_LOGMEAL_API_KEY";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        headers.set("Authorization", apiKey);

        org.springframework.util.MultiValueMap<String, Object> body = new org.springframework.util.LinkedMultiValueMap<>();
        body.add("image", new org.springframework.core.io.ByteArrayResource(imageBytes) {
            @Override
            public String getFilename() {
                return "upload.jpg";
            }
        });

        HttpEntity<org.springframework.util.MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(apiUrl, requestEntity, String.class);

        return new ResponseEntity<>(response.getBody(), response.getStatusCode());
    }

    @GetMapping("/ping")
    public String ping() {
        return "BJU Analyzer backend is running";
    }
}
