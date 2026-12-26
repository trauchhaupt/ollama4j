/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.chat;

import io.github.ollama4j.models.request.OllamaCommonRequest;
import io.github.ollama4j.models.request.ThinkMode;
import io.github.ollama4j.models.request.ThinkModeSerializer;
import io.github.ollama4j.tools.Tool;
import io.github.ollama4j.utils.OllamaRequestBody;
import io.github.ollama4j.utils.Options;
import tools.jackson.databind.annotation.JsonSerialize;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Defines a Request to use against the ollama /api/chat endpoint.
 *
 * @see <a href=
 * "https://github.com/ollama/ollama/blob/main/docs/api.md#generate-a-chat-completion">Generate
 * Chat Completion</a>
 */
@SuppressWarnings({"unused", "UnusedReturnValue"})
public class OllamaChatRequest extends OllamaCommonRequest<OllamaChatRequest> implements OllamaRequestBody {

    private List<OllamaChatMessage> messages = new ArrayList<>();
    private List<Tool> tools = new ArrayList<>();

    @JsonSerialize(using = ThinkModeSerializer.class)
    private ThinkMode think;

    /**
     * Controls whether tools are automatically executed.
     *
     * <p>If set to {@code true} (the default), tools will be automatically used/applied by the
     * library. If set to {@code false}, tool calls will be returned to the client for manual
     * handling.
     *
     * <p>Disabling this should be an explicit operation.
     */
    private boolean useTools = true;

    public OllamaChatRequest() {
        super();
    }

    public OllamaChatRequest(String model, ThinkMode think, List<OllamaChatMessage> messages) {
        super();
        this.model = model;
        this.messages = messages;
        this.think = think;
    }

    public OllamaChatRequest(String model,
                             Object format,
                             Map<String, Object> options,
                             String template,
                             boolean stream,
                             String keepAlive,
                             List<OllamaChatMessage> messages,
                             List<Tool> tools,
                             ThinkMode think,
                             boolean useTools) {
        super(model, format, options, template, stream, keepAlive);
        this.messages = messages;
        this.tools = tools;
        this.think = think;
        this.useTools = useTools;

    }

    public static OllamaChatRequest builder() {
        OllamaChatRequest req = new OllamaChatRequest();
        req.setMessages(new ArrayList<>());
        return req;
    }

    // --- Builder-like fluent API methods ---

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof OllamaChatRequest)) {
            return false;
        }
        return this.toString().equals(o.toString());
    }

    public OllamaChatRequest withModel(String model) {
        this.setModel(model);
        return this;
    }

    public OllamaChatRequest withMessage(OllamaChatMessageRole role, String content) {
        return withMessage(role, content, new ArrayList<>());
    }

    public OllamaChatRequest withMessage(
            OllamaChatMessageRole role, String content, List<OllamaChatToolCalls> toolCalls) {
        if (this.messages == null || this.messages == Collections.<OllamaChatMessage>emptyList()) {
            this.messages = new ArrayList<>();
        }
        this.messages.add(new OllamaChatMessage(role, content, null, toolCalls, null));
        return this;
    }

    public OllamaChatRequest withMessage(
            OllamaChatMessageRole role,
            String content,
            List<OllamaChatToolCalls> toolCalls,
            List<File> images) {
        if (this.messages == null || this.messages == Collections.<OllamaChatMessage>emptyList()) {
            this.messages = new ArrayList<>();
        }

        List<byte[]> imagesAsBytes = new ArrayList<>();
        if (images != null) {
            for (File image : images) {
                try {
                    imagesAsBytes.add(java.nio.file.Files.readAllBytes(image.toPath()));
                } catch (java.io.IOException e) {
                    throw new RuntimeException(
                            "Failed to read image file: " + image.getAbsolutePath(), e);
                }
            }
        }
        this.messages.add(new OllamaChatMessage(role, content, null, toolCalls, imagesAsBytes));
        return this;
    }

    public OllamaChatRequest withMessages(List<OllamaChatMessage> messages) {
        this.setMessages(messages);
        return this;
    }

    public OllamaChatRequest withOptions(Options options) {
        if (options != null) {
            this.setOptions(options.getOptionsMap());
        }
        return this;
    }

    public OllamaChatRequest setGetJsonResponse() {
        this.setFormat("json");
        return this;
    }


    public List<OllamaChatMessage> getMessages() {
        return messages;
    }

    public OllamaChatRequest setMessages(List<OllamaChatMessage> messages) {
        this.messages = messages;
        return this;
    }

    public List<Tool> getTools() {
        return tools;
    }

    public OllamaChatRequest setTools(List<Tool> tools) {
        this.tools = tools;
        return this;
    }

    public ThinkMode getThink() {
        return think;
    }

    public OllamaChatRequest setThink(ThinkMode think) {
        this.think = think;
        return this;
    }

    public boolean isUseTools() {
        return useTools;
    }

    public OllamaChatRequest setUseTools(boolean useTools) {
        this.useTools = useTools;
        return this;
    }

    public OllamaChatRequest build() {
        return this;
    }

    public void reset() {
        // Only clear the messages, keep model and think as is
        if (this.messages == null || this.messages == Collections.<OllamaChatMessage>emptyList()) {
            this.messages = new ArrayList<>();
        } else {
            this.messages.clear();
        }
    }
}
