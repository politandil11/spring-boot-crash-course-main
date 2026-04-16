package com.amigoscode;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
/**
 * Service that provides AI chat capabilities using a ChatClient.
 *
 * <p>This service is a Spring-managed component and serves as a thin wrapper around
 * the underlying ChatClient. It constructs the ChatClient using a provided builder
 * and exposes a method to send prompts and receive textual responses.</p>
 */
public class AiService {

    private final ChatClient chatClient;

    /**
     * Constructs an AiService by building a ChatClient from the provided builder.
     *
     * @param builder the ChatClient.Builder used to configure and build the ChatClient instance
     */
    public AiService(ChatClient.Builder builder) {
        chatClient = builder.build();
    }

    /**
     * Sends a prompt to the underlying ChatClient and returns the content of the response.
     *
     * <p>This method forwards the provided prompt to the ChatClient, executes the call,
     * and extracts the textual content from the response object.</p>
     *
     * @param prompt the input prompt to send to the AI chat client
     * @return the textual content of the AI's response
     */
    public String chat(String prompt) {
        return chatClient
                .prompt(prompt)
                .call()
                .content();
    }
}