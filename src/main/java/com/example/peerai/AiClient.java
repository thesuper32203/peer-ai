package com.example.peerai;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.JsonParseException;

import java.net.http.HttpClient;
import java.util.List;
import java.util.Map;

public class AiClient {

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public String buildRequestBody(String question, String code)
            throws JsonProcessingException {

        String prompt = "Question:\n" + question
                + "\n\nCode:\n" + code;

        Map<String, Object> textPart = Map.of(
                "text",prompt
        );

        Map<String, Object> message = Map.of(
                "role","user",
                "parts", List.of(textPart)
        );

        Map<String,Object> responseBody = Map.of(
                "contents", List.of(message)
        );

        return mapper.writeValueAsString(responseBody);
    }
}
