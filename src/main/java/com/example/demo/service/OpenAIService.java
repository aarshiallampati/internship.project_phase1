package com.example.demo.service;

import com.openai.client.OpenAIClient;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;
import org.springframework.stereotype.Service;

@Service
public class OpenAIService {

    private final OpenAIClient client;

    public OpenAIService(OpenAIClient client) {
        this.client = client;
    }

    public String askOpenAI(String prompt) {
        try {
            if (prompt == null || prompt.isBlank()) {
                return "Prompt cannot be empty";
            }

            ResponseCreateParams params = ResponseCreateParams.builder()
                    .model("gpt-4.1-mini")
                    .input(prompt)
                    .build();

            Response response = client.responses().create(params);

            // safest extraction
            return response.output().toString();

        } catch (Exception ex) {
            ex.printStackTrace();

            if (ex.getMessage() != null && ex.getMessage().contains("429")) {
                return "OpenAI quota exceeded. Check billing.";
            }

            return "Something went wrong (OpenAI)";
        }
    }
}