package org.example;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Nodes {
    public static void main(String[] args) {
        String json = "{\"data\": {\"id\": 2, \"email\": \"a@b.com\"}, \"support\": {\"url\": \"https://...\", \"text\": \"To keep...\"}}";
        ObjectMapper mapper = new ObjectMapper();

        {
            try {
                JsonNode root = mapper.readTree(json);
                int id = root.path("data").path("id").asInt();
                String email = root.path("data").path("email").asText();
                String url = root.path("support").path("url").asText();
                System.out.println("ID: " + id);
                System.out.println("Email: " + email);
                System.out.println("URL: " + url);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
        }

    }
}



