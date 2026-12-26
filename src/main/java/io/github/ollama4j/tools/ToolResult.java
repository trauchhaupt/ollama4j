package io.github.ollama4j.tools;

import java.util.Map;

@SuppressWarnings("unused")
public class ToolResult {
    private String functionName;
    private Map<String, Object> functionArguments;
    private Object result;

    public ToolResult() {
        super();
    }

    public ToolResult(String functionName, Map<String, Object> functionArguments, Object result) {
        super();
        this.functionName = functionName;
        this.functionArguments = functionArguments;
        this.result = result;
    }

    public String getFunctionName() {
        return functionName;
    }

    public ToolResult setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public Map<String, Object> getFunctionArguments() {
        return functionArguments;
    }

    public ToolResult setFunctionArguments(Map<String, Object> functionArguments) {
        this.functionArguments = functionArguments;
        return this;
    }

    public Object getResult() {
        return result;
    }

    public ToolResult setResult(Object result) {
        this.result = result;
        return this;
    }
}
