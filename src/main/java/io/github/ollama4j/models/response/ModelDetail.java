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

import java.util.Map;
import java.util.Objects;

@SuppressWarnings({"unused", "UnusedReturnValue"})
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelDetail {
    private String license;

    @JsonProperty("modelfile")
    private String modelFile;

    private String parameters;
    private String template;
    private String system;
    private ModelMeta details;
    private String[] capabilities;

    /**
     * Dynamic model metadata returned by the Ollama API.
     * Values may be of type {@code String}, {@code Number}, {@code Boolean},
     * or nested {@code Map}/{@code List}. Cast accordingly after retrieval.
     */
    @JsonProperty("model_info")
    private Map<String, Object> modelInfo;

    public String getLicense() {
        return license;
    }

    public ModelDetail setLicense(String license) {
        this.license = license;
        return this;
    }

    public String getModelFile() {
        return modelFile;
    }

    public ModelDetail setModelFile(String modelFile) {
        this.modelFile = modelFile;
        return this;
    }

    public String getParameters() {
        return parameters;
    }

    public ModelDetail setParameters(String parameters) {
        this.parameters = parameters;
        return this;
    }

    public String getTemplate() {
        return template;
    }

    public ModelDetail setTemplate(String template) {
        this.template = template;
        return this;
    }

    public String getSystem() {
        return system;
    }

    public ModelDetail setSystem(String system) {
        this.system = system;
        return this;
    }

    public ModelMeta getDetails() {
        return details;
    }

    public ModelDetail setDetails(ModelMeta details) {
        this.details = details;
        return this;
    }

    public String[] getCapabilities() {
        return capabilities;
    }

    public ModelDetail setCapabilities(String[] capabilities) {
        this.capabilities = capabilities;
        return this;
    }

    public Map<String, Object> getModelInfo() {
        return modelInfo;
    }

    public ModelDetail setModelInfo(Map<String, Object> modelInfo) {
        this.modelInfo = modelInfo;
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass())
            return false;
        ModelDetail that = (ModelDetail) o;
        return Objects.equals(toString(), that.toString());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(toString());
    }

    @Override
    public String toString() {
        return Utils.getObjectMapper()
                .writerWithDefaultPrettyPrinter()
                .writeValueAsString(this);
    }
}
