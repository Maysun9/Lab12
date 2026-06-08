package com.example.blogsystem.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class OpenAiService {

    @Value("${openai.api.key}")
    private String openAiApiKey;

    @Value("${openai.api.url}")
    private String API_URL;

    private final RestTemplate restTemplate = new RestTemplate();

    private String callOpenAi(String prompt) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(openAiApiKey);

        Map<String, Object> body = Map.of("model", "gpt-4o-mini", "messages", List.of(
                Map.of("role", "user", "content", prompt)),
                "response_format", Map.of("type", "json_object")
        );

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
        Map response = restTemplate.postForObject(API_URL, request, Map.class);

        List choices = (List) response.get("choices");
        Map firstChoice = (Map) choices.get(0);
        Map message = (Map) firstChoice.get("message");
        return message.get("content").toString();
    }

    // 1. Summary — يرجع JSON من جملتين أو ثلاثة
    public String generateSummary(String body) {
        String prompt = """
                You are a professional blog summarizer.
                Summarize the following blog post in 2-3 sentences.
                Reply ONLY with a valid JSON object, no extra text, no markdown.
                Format:
                {"summary": "your summary here"}
                
                Blog content:
                """ + body;
        return callOpenAi(prompt);
    }

    public String suggestTitles(String body) {
        String prompt = """
                You are a creative blog title writer.
                Suggest exactly 3 creative and professional blog titles for the following content.
                Reply ONLY with a valid JSON object, no extra text, no markdown.
                Format:
                {"titles": ["title one", "title two", "title three"]}
                
                Blog content:
                """ + body;
        return callOpenAi(prompt);
    }
}