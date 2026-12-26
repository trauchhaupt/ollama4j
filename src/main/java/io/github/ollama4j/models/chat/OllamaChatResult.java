/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.chat;

import java.util.List;

import static io.github.ollama4j.utils.Utils.getObjectMapper;

/**
 * Specific chat-API result that contains the chat history sent to the model and appends the answer as {@link OllamaChatResult} given by the
 * {@link OllamaChatMessageRole#ASSISTANT} role.
 */
@SuppressWarnings("unused")
public class OllamaChatResult {

    private final List<OllamaChatMessage> chatHistory;
    private final OllamaChatResponseModel responseModel;

    public OllamaChatResult(
            OllamaChatResponseModel responseModel, List<OllamaChatMessage> chatHistory) {
        this.chatHistory = chatHistory;
        this.responseModel = responseModel;
        appendAnswerToChatHistory(responseModel);
    }

    private void appendAnswerToChatHistory(OllamaChatResponseModel response) {
        this.chatHistory.add(response.getMessage());
    }

    @Override
    public String toString() {
        return getObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(this);

    }

    public List<OllamaChatMessage> getChatHistory() {
        return chatHistory;
    }

    public OllamaChatResponseModel getResponseModel() {
        return responseModel;
    }
}
