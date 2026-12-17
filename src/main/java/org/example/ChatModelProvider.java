package org.example;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

public class ChatModelProvider {

    // Constructor privado: no se crean objetos de esta clase
    private ChatModelProvider() {}

    /**
     * Devuelve el modelo que usa la aplicación.
     * Para cambiar de Ollama a Groq, se cambia SOLO esta línea.
     */
    public static ChatModel getChatModel() {
        return ollama();
        // return groq();
    }

    /**
     * Modelo local de Ollama (contenedor ia-ollama, puerto 11434).
     */
    private static ChatModel ollama() {
        return OpenAiChatModel.builder()
                .baseUrl("http://localhost:11434/v1")
                .apiKey("ollama")                     // Ollama no la comprueba, pero no puede ir vacía
                .modelName("nemotron-3-nano:4b")
                .build();
    }

    /**
     * Modelo de Groq (en internet).
     * La clave se lee de la variable de entorno GROQ_API_KEY, nunca escrita en el código.
     */
    private static ChatModel groq() {
        return OpenAiChatModel.builder()
                .baseUrl("https://api.groq.com/openai/v1")
                .apiKey(System.getenv("GROQ_API_KEY"))
                .modelName("openai/gpt-oss-20b")
                .build();
    }
}
