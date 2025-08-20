package com.example.demo.test;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@RequestMapping("/predict")
@CrossOrigin(origins = "http://localhost:3000") // Cho phép chỉ yêu cầu từ localhost:3000
public class PredictionController {

    @PostMapping
    public String predict(@RequestBody PredictionRequest payload) {
        String image = payload.getImage();
        String flaskUrl = "http://localhost:5000/predict";

        try {
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.set("Content-Type", "application/json");

            // Tạo JSON body cho yêu cầu
            String requestJson = String.format("{\"image\":\"%s\"}", image);
            HttpEntity<String> entity = new HttpEntity<>(requestJson, headers);

            // Gửi yêu cầu POST tới Flask backend
            ResponseEntity<String> response = restTemplate.postForEntity(flaskUrl, entity, String.class);

            // Phân tích phản hồi từ Flask
            if (response.getStatusCode().is2xxSuccessful()) {
                // Phân tích JSON phản hồi
                String responseBody = response.getBody();
                JsonNode jsonResponse = new ObjectMapper().readTree(responseBody);
                return jsonResponse.get("label").asText();
            } else {
                return "Lỗi từ Flask server: " + response.getStatusCode();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Lỗi trong quá trình dự đoán: " + e.getMessage();
        }
    }
}

// DTO cho yêu cầu
class PredictionRequest {
    private String image;

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
