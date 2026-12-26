module ollama4j {
    requires com.fasterxml.jackson.annotation;
    requires java.net.http;
    requires org.apache.logging.log4j;
    requires org.jspecify;
    requires tools.jackson.core;
    requires tools.jackson.databind;
    requires tools.jackson.dataformat.yaml;
    requires jakarta.validation;

    exports io.github.ollama4j;
    exports io.github.ollama4j.models.chat;
    exports io.github.ollama4j.models.ps;
    exports io.github.ollama4j.models.request;
    exports io.github.ollama4j.models.response;
    exports io.github.ollama4j.models.embed;
    exports io.github.ollama4j.models.generate;
    exports io.github.ollama4j.exceptions;
    exports io.github.ollama4j.tools;
    exports io.github.ollama4j.utils;
}