/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.chat;

import io.github.ollama4j.models.generate.OllamaGenerateTokenHandler;

@SuppressWarnings({"unused", "UnusedReturnValue"})
public class OllamaChatStreamObserver implements OllamaChatTokenHandler {
    private OllamaGenerateTokenHandler thinkingStreamHandler;
    private OllamaGenerateTokenHandler responseStreamHandler;

    public OllamaChatStreamObserver() {
    }

    public OllamaChatStreamObserver(OllamaGenerateTokenHandler thinkingStreamHandler, OllamaGenerateTokenHandler responseStreamHandler) {
    }

    public OllamaGenerateTokenHandler getThinkingStreamHandler() {
        return thinkingStreamHandler;
    }

    public OllamaChatStreamObserver setThinkingStreamHandler(OllamaGenerateTokenHandler thinkingStreamHandler) {
        this.thinkingStreamHandler = thinkingStreamHandler;
        return this;
    }

    public OllamaGenerateTokenHandler getResponseStreamHandler() {
        return responseStreamHandler;
    }

    public OllamaChatStreamObserver setResponseStreamHandler(OllamaGenerateTokenHandler responseStreamHandler) {
        this.responseStreamHandler = responseStreamHandler;
        return this;
    }

    @Override
    public void accept(OllamaChatResponseModel token) {
        if (responseStreamHandler == null || token == null || token.getMessage() == null) {
            return;
        }

        String thinking = token.getMessage().getThinking();
        String response = token.getMessage().getResponse();

        boolean hasThinking = thinking != null && !thinking.isEmpty();
        boolean hasResponse = response != null && !response.isEmpty();

        if (!hasResponse && hasThinking && thinkingStreamHandler != null) {
            thinkingStreamHandler.accept(thinking);
        } else if (hasResponse) {
            responseStreamHandler.accept(response);
        }
    }
}
