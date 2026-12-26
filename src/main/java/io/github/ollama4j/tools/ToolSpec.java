package io.github.ollama4j.tools;

import io.github.ollama4j.utils.Utils;

import java.util.Objects;

@SuppressWarnings("unused")
public class ToolSpec {
    private String name;
    private String description;
    private Parameters parameters;

    public String getName() {
        return name;
    }

    public ToolSpec setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public ToolSpec setDescription(String description) {
        this.description = description;
        return this;
    }

    public Parameters getParameters() {
        return parameters;
    }

    public ToolSpec setParameters(Parameters parameters) {
        this.parameters = parameters;
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ToolSpec toolSpec = (ToolSpec) o;
        return Objects.equals(name, toolSpec.name) &&
                Objects.equals(description, toolSpec.description) &&
                Objects.equals(parameters, toolSpec.parameters);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, description, parameters);
    }

    @Override
    public String toString() {
        return Utils.getObjectMapper()
                .writerWithDefaultPrettyPrinter()
                .writeValueAsString(this);
    }
}
