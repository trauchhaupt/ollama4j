/*
 * Ollama4j - Java library for interacting with Ollama server.
 * Copyright (c) 2025 Amith Koujalgi and contributors.
 *
 * Licensed under the MIT License (the "License");
 * you may not use this file except in compliance with the License.
 *
 */
package io.github.ollama4j.models.ps;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelProcessesResult {
    @JsonProperty("models")
    private List<ModelProcess> models;

    public List<ModelProcess> getModels() {
        return models;
    }

    public ModelProcessesResult setModels(List<ModelProcess> models) {
        this.models = models;
        return this;
    }
}
