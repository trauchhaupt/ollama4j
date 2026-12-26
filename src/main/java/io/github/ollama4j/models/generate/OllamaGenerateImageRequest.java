/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.generate;

import io.github.ollama4j.utils.OllamaRequestBody;

@SuppressWarnings("unused")
public class OllamaGenerateImageRequest implements OllamaRequestBody {
    private String model;
    private String prompt;
    private Integer width;
    private Integer height;

    public String getModel() {
        return model;
    }

    public OllamaGenerateImageRequest setModel(String model) {
        this.model = model;
        return this;
    }

    public String getPrompt() {
        return prompt;
    }

    public OllamaGenerateImageRequest setPrompt(String prompt) {
        this.prompt = prompt;
        return this;
    }

    public Integer getWidth() {
        return width;
    }

    public OllamaGenerateImageRequest setWidth(Integer width) {
        this.width = width;
        return this;
    }

    public Integer getHeight() {
        return height;
    }

    public OllamaGenerateImageRequest setHeight(Integer height) {
        this.height = height;
        return this;
    }
}
