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

import java.time.OffsetDateTime;

@SuppressWarnings({"unused", "UnusedReturnValue"})
@JsonIgnoreProperties(ignoreUnknown = true)
public class Model {

    private String name;

    @JsonProperty("model")
    private String modelIdentifier;

    @JsonProperty("modified_at")
    private OffsetDateTime modifiedAt;

    @JsonProperty("expires_at")
    private OffsetDateTime expiresAt;

    private String digest;
    private long size;

    @JsonProperty("details")
    private ModelMeta modelMeta;

    @JsonProperty("capabilities")
    private String[] capabilities;

    /**
     * Returns the model name without its version
     *
     * @return model name
     */
    public String getModelName() {
        return name.split(":")[0];
    }

    /**
     * Returns the model version without its name
     *
     * @return model version
     */
    public String getModelVersion() {
        return name.split(":")[1];
    }

    public String getName() {
        return name;
    }

    public Model setName(String name) {
        this.name = name;
        return this;
    }

    public String getModelIdentifier() {
        return modelIdentifier;
    }

    public Model setModelIdentifier(String modelIdentifier) {
        this.modelIdentifier = modelIdentifier;
        return this;
    }

    public OffsetDateTime getModifiedAt() {
        return modifiedAt;
    }

    public Model setModifiedAt(OffsetDateTime modifiedAt) {
        this.modifiedAt = modifiedAt;
        return this;
    }

    public OffsetDateTime getExpiresAt() {
        return expiresAt;
    }

    public Model setExpiresAt(OffsetDateTime expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public String getDigest() {
        return digest;
    }

    public Model setDigest(String digest) {
        this.digest = digest;
        return this;
    }

    public long getSize() {
        return size;
    }

    public Model setSize(long size) {
        this.size = size;
        return this;
    }

    public ModelMeta getModelMeta() {
        return modelMeta;
    }

    public Model setModelMeta(ModelMeta modelMeta) {
        this.modelMeta = modelMeta;
        return this;
    }

    public String[] getCapabilities() {
        return capabilities;
    }

    public Model setCapabilities(String[] capabilities) {
        this.capabilities = capabilities;
        return this;
    }

    @Override
    public String toString() {
        return Utils.getObjectMapper()
                .writerWithDefaultPrettyPrinter()
                .writeValueAsString(this);
    }
}
