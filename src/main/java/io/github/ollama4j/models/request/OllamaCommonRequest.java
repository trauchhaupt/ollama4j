/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.ollama4j.utils.Utils;

import java.util.Map;
import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public abstract class OllamaCommonRequest<T extends OllamaCommonRequest<T>> {

    protected String model;

    /**
     * The value can either be
     * <pre>{@code json }</pre>
     * or
     * <pre>{@code {"key1": "val1", "key2": "val2"} }</pre>
     */
    @JsonProperty(value = "format", required = false, defaultValue = "json")
    protected Object format;

    protected Map<String, Object> options;
    protected String template;
    protected boolean stream;

    @JsonProperty(value = "keep_alive")
    protected String keepAlive;

    protected OllamaCommonRequest() {
    }

    protected OllamaCommonRequest(String model,
                                  Object format,
                                  Map<String, Object> options,
                                  String template,
                                  boolean stream,
                                  String keepAlive) {
        this.model = model;
        this.format = format;
        this.options = options;
        this.template = template;
        this.stream = stream;
        this.keepAlive = keepAlive;
    }

    public String toString() {
        return Utils.getObjectMapper()
                .writerWithDefaultPrettyPrinter()
                .writeValueAsString(this);
    }

    public String getModel() {
        return model;
    }

    public T setModel(String model) {
        this.model = model;
        return self();
    }

    @SuppressWarnings("unchecked")
    private T self() {
        return (T) this;
    }

    public Object getFormat() {
        return format;
    }

    public T setFormat(Object format) {
        this.format = format;
        return self();
    }

    public Map<String, Object> getOptions() {
        return options;
    }

    public T setOptions(Map<String, Object> options) {
        this.options = options;
        return self();
    }

    public String getTemplate() {
        return template;
    }

    public T setTemplate(String template) {
        this.template = template;
        return self();
    }

    public boolean isStream() {
        return stream;
    }

    public T setStream(boolean stream) {
        this.stream = stream;
        return self();
    }

    public String getKeepAlive() {
        return keepAlive;
    }

    public T setKeepAlive(String keepAlive) {
        this.keepAlive = keepAlive;
        return self();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OllamaCommonRequest<?> that = (OllamaCommonRequest<?>) o;
        return stream == that.stream && Objects.equals(model, that.model) && Objects.equals(format, that.format) && Objects.equals(options, that.options) && Objects.equals(template, that.template) && Objects.equals(keepAlive, that.keepAlive);
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, format, options, template, stream, keepAlive);
    }


}
