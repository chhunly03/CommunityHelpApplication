package com.communityhelp.feature.service.impl;

import com.communityhelp.feature.service.TelegramService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TelegramServiceImpl implements TelegramService {

    @Value("${telegram.bot.token}")
    private String botToken;

    @Value("${telegram.chat.id}")
    private String chatId;

    private final RestTemplate restTemplate =
            new RestTemplate();

    @Override
    public void sendMessage(String message) {

        String url = "https://api.telegram.org/bot"
                        + botToken
                        + "/sendMessage";

        Map<String, Object> body = new HashMap<>();

        body.put("chat_id", chatId);

        body.put("text", message);

        body.put("parse_mode", "HTML");

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                String.class
        );
    }
}