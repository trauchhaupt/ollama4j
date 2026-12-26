package io.github.ollama4j.agent;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@SuppressWarnings("unused")
public class AgentToolParameter {
    /** The parameter's type (e.g., string, number, etc.) */
    private String type;

    /** Description of the parameter */
    private String description;

    /** Whether this parameter is required */
    private boolean required;

    /**
     * Enum values (if any) that this parameter may take; mapped from 'enum' in YAML/JSON
     */
    @JsonProperty("enum")
    private List<String> enumValues;

    public String getType() {
        return type;
    }

    public AgentToolParameter setType(String type) {
        this.type = type;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public AgentToolParameter setDescription(String description) {
        this.description = description;
        return this;
    }

    public boolean isRequired() {
        return required;
    }

    public AgentToolParameter setRequired(boolean required) {
        this.required = required;
        return this;
    }

    public List<String> getEnumValues() {
        return enumValues;
    }

    public AgentToolParameter setEnumValues(List<String> enumValues) {
        this.enumValues = enumValues;
        return this;
    }
}
