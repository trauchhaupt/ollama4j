package io.github.ollama4j.tools;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ObjectNode;
import tools.jackson.databind.node.StringNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@SuppressWarnings({"UnusedReturnValue", "unused"})
public class Parameters {
    private Map<String, Property> properties;
    private List<String> required = new ArrayList<>();

    public static Parameters of(Map<String, Property> properties) {
        Parameters params = new Parameters();
        params.setProperties(properties);
        // Optionally, populate required from properties' required flags
        if (properties != null) {
            for (Map.Entry<String, Property> entry : properties.entrySet()) {
                if (entry.getValue() != null && entry.getValue().isRequired()) {
                    params.getRequired().add(entry.getKey());
                }
            }
        }
        return params;
    }

    @Override
    public String toString() {
        ObjectMapper mapper = JsonMapper.builder().build();
        ObjectNode node = mapper.createObjectNode();
        node.put("type", "object");
        if (properties != null) {
            ObjectNode propsNode = node.putObject("properties");
            for (Map.Entry<String, Property> entry : properties.entrySet()) {
                ObjectNode propNode = propsNode.putObject(entry.getKey());
                Property prop = entry.getValue();
                propNode.put("type", prop.getType());
                propNode.put("description", prop.getDescription());
                if (prop.getEnumValues() != null) {
                    propNode.putArray("enum")
                            .addAll(prop.getEnumValues().stream()
                                    .map(StringNode::new)
                                    .toList());
                }
                if (prop.getItems() != null) {
                    propNode.set("items", mapper.valueToTree(prop.getItems()));
                }
            }
        }
        if (required != null && !required.isEmpty()) {
            node.putArray("required")
                    .addAll(required.stream()
                            .map(StringNode::new)
                            .toList());
        }
        return node.toPrettyString();
    }

    public Map<String, Property> getProperties() {
        return properties;
    }

    public Parameters setProperties(Map<String, Property> properties) {
        this.properties = properties;
        return this;
    }

    public List<String> getRequired() {
        return required;
    }

    public Parameters setRequired(List<String> required) {
        this.required = required;
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Parameters that = (Parameters) o;
        return Objects.equals(toString(), that.toString());
    }

    @Override
    public int hashCode() {
        return Objects.hash(toString());
    }
}
