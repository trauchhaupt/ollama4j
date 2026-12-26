package io.github.ollama4j.models.ps;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@SuppressWarnings("unused")
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelDetails {
    @JsonProperty("parent_model")
    private String parentModel;

    @JsonProperty("format")
    private String format;

    @JsonProperty("family")
    private String family;

    @JsonProperty("families")
    private List<String> families;

    @JsonProperty("parameter_size")
    private String parameterSize;

    @JsonProperty("quantization_level")
    private String quantizationLevel;

    public String getParentModel() {
        return parentModel;
    }

    public ModelDetails setParentModel(String parentModel) {
        this.parentModel = parentModel;
        return this;
    }

    public String getFormat() {
        return format;
    }

    public ModelDetails setFormat(String format) {
        this.format = format;
        return this;
    }

    public String getFamily() {
        return family;
    }

    public ModelDetails setFamily(String family) {
        this.family = family;
        return this;
    }

    public List<String> getFamilies() {
        return families;
    }

    public ModelDetails setFamilies(List<String> families) {
        this.families = families;
        return this;
    }

    public String getParameterSize() {
        return parameterSize;
    }

    public ModelDetails setParameterSize(String parameterSize) {
        this.parameterSize = parameterSize;
        return this;
    }

    public String getQuantizationLevel() {
        return quantizationLevel;
    }

    public ModelDetails setQuantizationLevel(String quantizationLevel) {
        this.quantizationLevel = quantizationLevel;
        return this;
    }
}
