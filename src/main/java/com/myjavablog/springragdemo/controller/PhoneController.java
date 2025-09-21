package com.myjavablog.springragdemo.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class PhoneController {

    private final OpenAiChatModel openAiChatModel;

    private final VectorStore vectorStore;

    public PhoneController(OpenAiChatModel openAiChatModel, VectorStore vectorStore) {
        this.openAiChatModel = openAiChatModel;
        this.vectorStore = vectorStore;
    }

    @GetMapping("/withoutrag/phone/{query}")
    public String getPhoneDetails(@PathVariable String query) {

        return ChatClient
                .builder(openAiChatModel)
                .build()
                .prompt(query)
                .call()
                .content();

    }

    @GetMapping("/withrag/phone/{query}")
    public String getPhoneDetailsWithRag(@PathVariable String query) {

        return ChatClient
                .builder(openAiChatModel)
                .build()
                .prompt(query)
                .advisors(new QuestionAnswerAdvisor(vectorStore))
                .call()
                .content();

    }
}
