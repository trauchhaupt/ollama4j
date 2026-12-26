package io.github.ollama4j.agent;

import io.github.ollama4j.tools.ToolFunction;
import io.github.ollama4j.tools.ToolSpec;

@SuppressWarnings({"unused", "UnusedReturnValue"})
public class AgentToolSpec extends ToolSpec {
    /**
     * Fully qualified class name of the tool's {@link ToolFunction} implementation
     */
    private String toolFunctionFQCN = null;

    /**
     * Instance of the {@link ToolFunction} to invoke
     */
    private ToolFunction toolFunctionInstance = null;

    public String getToolFunctionFQCN() {
        return toolFunctionFQCN;
    }

    public AgentToolSpec setToolFunctionFQCN(String toolFunctionFQCN) {
        this.toolFunctionFQCN = toolFunctionFQCN;
        return this;
    }

    public ToolFunction getToolFunctionInstance() {
        return toolFunctionInstance;
    }

    public AgentToolSpec setToolFunctionInstance(ToolFunction toolFunctionInstance) {
        this.toolFunctionInstance = toolFunctionInstance;
        return this;
    }


}
