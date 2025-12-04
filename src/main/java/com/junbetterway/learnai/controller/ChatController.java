package com.junbetterway.learnai.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @author junbetterway
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/chats")
public class ChatController {

    @GetMapping
    public String basicChat(Model model) {
        model.addAttribute("header", "AI Chat Bot");
        model.addAttribute("subHeader", "AI-assisted chat powered powered by Langchain4j");
        return "/chats/inbox";
    }

    @GetMapping("/rag")
    public String ragChat(Model model) {
        model.addAttribute("header", "AI Chat Bot powered by RAG");
        model.addAttribute("subHeader", "AI-assisted chat powered by Retrieval-Augmented Generation (RAG).");
        return "/chats/inbox";
    }

    @GetMapping("/agentic")
    public String agenticChat(Model model) {
        model.addAttribute("header", "AI Chat Bot powered by RAG infused with Agentic AI");
        model.addAttribute("subHeader", "AI-assisted chat powered by Retrieval-Augmented Generation (RAG) infused with Agentic AI.");
        return "/chats/inbox";
    }

}
