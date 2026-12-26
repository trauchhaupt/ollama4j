/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.ollama4j.utils.Utils;

@SuppressWarnings({"unused", "UnusedReturnValue"})
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelMeta {
    @JsonProperty("format")
    private String format;

    @JsonProperty("family")
    private String family;

    @JsonProperty("families")
    private String[] families;

    @JsonProperty("parameter_size")
    private String parameterSize;

    @JsonProperty("quantization_level")
    private String quantizationLevel;

    public String getFormat() {
        return format;
    }

    public ModelMeta setFormat(String format) {
        this.format = format;
        return this;
    }

    public String getFamily() {
        return family;
    }

    public ModelMeta setFamily(String family) {
        this.family = family;
        return this;
    }

    public String[] getFamilies() {
        return families;
    }

    public ModelMeta setFamilies(String[] families) {
        this.families = families;
        return this;
    }

    public String getParameterSize() {
        return parameterSize;
    }

    public ModelMeta setParameterSize(String parameterSize) {
        this.parameterSize = parameterSize;
        return this;
    }

    public String getQuantizationLevel() {
        return quantizationLevel;
    }

    public ModelMeta setQuantizationLevel(String quantizationLevel) {
        this.quantizationLevel = quantizationLevel;
        return this;
    }

    @Override
    public String toString() {
        return Utils.getObjectMapper()
                .writerWithDefaultPrettyPrinter()
                .writeValueAsString(this);
    }
}
