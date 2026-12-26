package io.github.ollama4j.models.ps;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@SuppressWarnings("unused")
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelProcess {
    @JsonProperty("name")
    private String name;

    @JsonProperty("model")
    private String model;

    @JsonProperty("size")
    private long size;

    @JsonProperty("digest")
    private String digest;

    @JsonProperty("details")
    private ModelDetails details;

    @JsonProperty("expires_at")
    private String expiresAt;

    @JsonProperty("size_vram")
    private long sizeVram;

    public String getName() {
        return name;
    }

    public ModelProcess setName(String name) {
        this.name = name;
        return this;
    }

    public String getModel() {
        return model;
    }

    public ModelProcess setModel(String model) {
        this.model = model;
        return this;
    }

    public long getSize() {
        return size;
    }

    public ModelProcess setSize(long size) {
        this.size = size;
        return this;
    }

    public String getDigest() {
        return digest;
    }

    public ModelProcess setDigest(String digest) {
        this.digest = digest;
        return this;
    }

    public ModelDetails getDetails() {
        return details;
    }

    public ModelProcess setDetails(ModelDetails details) {
        this.details = details;
        return this;
    }

    public String getExpiresAt() {
        return expiresAt;
    }

    public ModelProcess setExpiresAt(String expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public long getSizeVram() {
        return sizeVram;
    }

    public ModelProcess setSizeVram(long sizeVram) {
        this.sizeVram = sizeVram;
        return this;
    }
}
