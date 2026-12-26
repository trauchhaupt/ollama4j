package io.github.ollama4j.tools;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

@SuppressWarnings("unused")
public class Property {
    private String type;
    private String description;

    @JsonProperty("enum")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private List<String> enumValues;

    /**
     * Element schema of an {@code array} parameter, such as {@code {"type": "string"}}.
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Map<String, Object> items;

    @JsonIgnore
    private boolean required;

    public String getType() {
        return type;
    }

    public Property setType(String type) {
        this.type = type;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public Property setDescription(String description) {
        this.description = description;
        return this;
    }

    public List<String> getEnumValues() {
        return enumValues;
    }

    public Property setEnumValues(List<String> enumValues) {
        this.enumValues = enumValues;
        return this;
    }

    public Map<String, Object> getItems() {
        return items;
    }

    public Property setItems(Map<String, Object> items) {
        this.items = items;
        return this;
    }

    public boolean isRequired() {
        return required;
    }

    public Property setRequired(boolean required) {
        this.required = required;
        return this;
    }
}
