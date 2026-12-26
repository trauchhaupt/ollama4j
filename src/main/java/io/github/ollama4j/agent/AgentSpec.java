package io.github.ollama4j.agent;

import java.util.List;

/**
 * Bean describing an agent as definable from YAML.
 *
 * <ul>
 *   <li>{@code name}: Agent display name
 *   <li>{@code description}: Freeform description
 *   <li>{@code tools}: List of tools/functions to enable
 *   <li>{@code host}: Target Ollama host address
 *   <li>{@code model}: Name of Ollama model to use
 *   <li>{@code customPrompt}: Agent's custom base prompt
 *   <li>{@code requestTimeoutSeconds}: Timeout for requests
 * </ul>
 */
@SuppressWarnings("unused")
public class AgentSpec {
    private String name;
    private String description;
    private List<AgentToolSpec> tools;
    private String host;
    private String model;
    private String customPrompt;
    private int requestTimeoutSeconds = 120;

    public String getName() {
        return name;
    }

    public AgentSpec setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public AgentSpec setDescription(String description) {
        this.description = description;
        return this;
    }

    public List<AgentToolSpec> getTools() {
        return tools;
    }

    public AgentSpec setTools(List<AgentToolSpec> tools) {
        this.tools = tools;
        return this;
    }

    public String getHost() {
        return host;
    }

    public AgentSpec setHost(String host) {
        this.host = host;
        return this;
    }

    public String getModel() {
        return model;
    }

    public AgentSpec setModel(String model) {
        this.model = model;
        return this;
    }

    public String getCustomPrompt() {
        return customPrompt;
    }

    public AgentSpec setCustomPrompt(String customPrompt) {
        this.customPrompt = customPrompt;
        return this;
    }

    public int getRequestTimeoutSeconds() {
        return requestTimeoutSeconds;
    }

    public AgentSpec setRequestTimeoutSeconds(int requestTimeoutSeconds) {
        this.requestTimeoutSeconds = requestTimeoutSeconds;
        return this;
    }
}
