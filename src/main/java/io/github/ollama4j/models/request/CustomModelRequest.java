/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.request;

import java.util.List;
import java.util.Map;

import static io.github.ollama4j.utils.Utils.getObjectMapper;

@SuppressWarnings({"unused", "UnusedReturnValue"})
public class CustomModelRequest {
    private String model;
    private String from;
    private Map<String, String> files;
    private Map<String, String> adapters;
    private String template;
    private Object license;
    private String system;
    private Map<String, Object> parameters;
    private List<Object> messages;
    private Boolean stream;
    private Boolean quantize;

    public CustomModelRequest() {
        this.stream = true;
        this.quantize = false;
    }

    public String getModel() {
        return model;
    }

    public CustomModelRequest setModel(String model) {
        this.model = model;
        return this;
    }

    public String getFrom() {
        return from;
    }

    public CustomModelRequest setFrom(String from) {
        this.from = from;
        return this;
    }

    public Map<String, String> getFiles() {
        return files;
    }

    public CustomModelRequest setFiles(Map<String, String> files) {
        this.files = files;
        return this;
    }

    public Map<String, String> getAdapters() {
        return adapters;
    }

    public CustomModelRequest setAdapters(Map<String, String> adapters) {
        this.adapters = adapters;
        return this;
    }

    public String getTemplate() {
        return template;
    }

    public CustomModelRequest setTemplate(String template) {
        this.template = template;
        return this;
    }

    public Object getLicense() {
        return license;
    }

    public CustomModelRequest setLicense(Object license) {
        this.license = license;
        return this;
    }

    public String getSystem() {
        return system;
    }

    public CustomModelRequest setSystem(String system) {
        this.system = system;
        return this;
    }

    public Map<String, Object> getParameters() {
        return parameters;
    }

    public CustomModelRequest setParameters(Map<String, Object> parameters) {
        this.parameters = parameters;
        return this;
    }

    public List<Object> getMessages() {
        return messages;
    }

    public CustomModelRequest setMessages(List<Object> messages) {
        this.messages = messages;
        return this;
    }

    public Boolean getStream() {
        return stream;
    }

    public CustomModelRequest setStream(Boolean stream) {
        this.stream = stream;
        return this;
    }

    public Boolean getQuantize() {
        return quantize;
    }

    public CustomModelRequest setQuantize(Boolean quantize) {
        this.quantize = quantize;
        return this;
    }

    @Override
    public String toString() {
        return getObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(this);
    }
}
