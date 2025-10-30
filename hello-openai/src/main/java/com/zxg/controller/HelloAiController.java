package com.zxg.controller;

import org.springframework.ai.chat.ChatClient;
import org.springframework.ai.chat.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * @author 29983
 * @date 2025/6/17
 */
@RestController
public class HelloAiController {
    // 负责处理OpenAI的bean，所需参数来自properties文件
    private final ChatClient chatClient;

    public HelloAiController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @PostMapping("/ai/simple")
    public Map<String, String> simple(@RequestBody Map<String,String> map) {
        return Map.of("generation", chatClient.call(map.get("message")));
    }

    @PostMapping("/ai/simplePrompt")
    public String simplePrompt(@RequestBody Map<String,String> map) {
        PromptTemplate template = new PromptTemplate("用户问{question}，你作为客服回答：{answer}");
        Prompt prompt = template.create(Map.of("question", "如何退款", "answer", "点击订单-申请售后……"));
        ChatResponse call = chatClient.call(prompt);

        return "";
    }
}
