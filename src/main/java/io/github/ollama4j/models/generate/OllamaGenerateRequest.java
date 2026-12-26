/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.generate;

import io.github.ollama4j.models.request.OllamaCommonRequest;
import io.github.ollama4j.models.request.ThinkMode;
import io.github.ollama4j.models.request.ThinkModeSerializer;
import io.github.ollama4j.tools.Tool;
import io.github.ollama4j.utils.OllamaRequestBody;
import io.github.ollama4j.utils.Options;
import tools.jackson.databind.annotation.JsonSerialize;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;

@SuppressWarnings({"UnusedReturnValue", "unused"})
public class OllamaGenerateRequest extends OllamaCommonRequest<OllamaGenerateRequest> implements OllamaRequestBody {

    private String prompt;
    private String suffix;
    private List<String> images;
    private String system;
    private List<Integer> context;
    private boolean raw;

    @JsonSerialize(using = ThinkModeSerializer.class)
    private ThinkMode think;

    private boolean useTools;
    private List<Tool> tools;

    public OllamaGenerateRequest() {
    }

    public OllamaGenerateRequest(String model, String prompt) {
        this.model = model;
        this.prompt = prompt;
    }

    public OllamaGenerateRequest(String model, String prompt, List<String> images) {
        this.model = model;
        this.prompt = prompt;
        this.images = images;
    }

    // --- Builder-style methods ---

    public static OllamaGenerateRequest builder() {
        return new OllamaGenerateRequest();
    }

    public OllamaGenerateRequest withPrompt(String prompt) {
        this.setPrompt(prompt);
        return this;
    }

    public OllamaGenerateRequest withSuffix(String suffix) {
        this.setSuffix(suffix);
        return this;
    }

    public OllamaGenerateRequest withTools(List<Tool> tools) {
        this.setTools(tools);
        return this;
    }

    public OllamaGenerateRequest withModel(String model) {
        this.setModel(model);
        return this;
    }

    public OllamaGenerateRequest withGetJsonResponse() {
        this.setFormat("json");
        return this;
    }

    public OllamaGenerateRequest withOptions(Options options) {
        this.setOptions(options.getOptionsMap());
        return this;
    }

    public OllamaGenerateRequest withTemplate(String template) {
        this.setTemplate(template);
        return this;
    }

    public OllamaGenerateRequest withStreaming(boolean streaming) {
        this.setStream(streaming);
        return this;
    }

    public OllamaGenerateRequest withKeepAlive(String keepAlive) {
        this.setKeepAlive(keepAlive);
        return this;
    }

    public OllamaGenerateRequest withRaw(boolean raw) {
        this.setRaw(raw);
        return this;
    }

    public OllamaGenerateRequest withThink(ThinkMode think) {
        this.setThink(think);
        return this;
    }

    public OllamaGenerateRequest withUseTools(boolean useTools) {
        this.setUseTools(useTools);
        return this;
    }

    public OllamaGenerateRequest withFormat(Map<String, Object> format) {
        this.setFormat(format);
        return this;
    }

    public OllamaGenerateRequest withSystem(String system) {
        this.setSystem(system);
        return this;
    }

    public OllamaGenerateRequest withContext(List<Integer> context) {
        this.setContext(context);
        return this;
    }

    public OllamaGenerateRequest withImagesBase64(List<String> images) {
        this.setImages(images);
        return this;
    }

    public OllamaGenerateRequest withImages(List<File> imageFiles) throws IOException {
        List<String> encodedImages = new ArrayList<>();
        for (File imageFile : imageFiles) {
            encodedImages.add(
                    Base64.getEncoder().encodeToString(Files.readAllBytes(imageFile.toPath())));
        }
        this.setImages(encodedImages);
        return this;
    }

    public String getPrompt() {
        return prompt;
    }

    public OllamaGenerateRequest setPrompt(String prompt) {
        this.prompt = prompt;
        return this;
    }

    public String getSuffix() {
        return suffix;
    }

    public OllamaGenerateRequest setSuffix(String suffix) {
        this.suffix = suffix;
        return this;
    }

    public List<String> getImages() {
        return images;
    }

    public OllamaGenerateRequest setImages(List<String> images) {
        this.images = images;
        return this;
    }

    public String getSystem() {
        return system;
    }

    public OllamaGenerateRequest setSystem(String system) {
        this.system = system;
        return this;
    }

    public List<Integer> getContext() {
        return context;
    }

    public OllamaGenerateRequest setContext(List<Integer> context) {
        this.context = context;
        return this;
    }

    public boolean isRaw() {
        return raw;
    }

    public OllamaGenerateRequest setRaw(boolean raw) {
        this.raw = raw;
        return this;
    }

    public ThinkMode getThink() {
        return think;
    }

    public OllamaGenerateRequest setThink(ThinkMode think) {
        this.think = think;
        return this;
    }

    public boolean isUseTools() {
        return useTools;
    }

    public OllamaGenerateRequest setUseTools(boolean useTools) {
        this.useTools = useTools;
        return this;
    }

    public List<Tool> getTools() {
        return tools;
    }

    public OllamaGenerateRequest setTools(List<Tool> tools) {
        this.tools = tools;
        return this;
    }

    public OllamaGenerateRequest build() {
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof OllamaGenerateRequest)) {
            return false;
        }
        return this.toString().equals(o.toString());
    }


}
