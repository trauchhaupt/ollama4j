package io.github.ollama4j.tools;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.ollama4j.utils.Utils;

import java.util.Objects;

public class Tool {
    @JsonProperty("function")
    private ToolSpec toolSpec;

    private String type = "function";
    @JsonIgnore
    private ToolFunction toolFunction;

    public ToolSpec getToolSpec() {
        return toolSpec;
    }

    public Tool setToolSpec(ToolSpec toolSpec) {
        this.toolSpec = toolSpec;
        return this;
    }

    public String getType() {
        return type;
    }

    public Tool setType(String type) {
        this.type = type;
        return this;
    }

    public ToolFunction getToolFunction() {
        return toolFunction;
    }

    public Tool setToolFunction(ToolFunction toolFunction) {
        this.toolFunction = toolFunction;
        return this;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass())
            return false;
        Tool tool = (Tool) o;
        return Objects.equals(toolSpec, tool.toolSpec) &&
                Objects.equals(type, tool.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(toolSpec, type);
    }

    @Override
    public String toString() {
        return Utils.getObjectMapper()
                .writerWithDefaultPrettyPrinter()
                .writeValueAsString(this);
    }
}
