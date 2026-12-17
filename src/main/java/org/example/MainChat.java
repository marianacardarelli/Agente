package org.example;

import dev.langchain4j.model.chat.ChatModel;

import java.util.Scanner;

public class MainChat {
    static void main() {
        // 1. Pedir el modelo (Ollama o Groq, según ChatModelProvider)
        ChatModel modelo = ChatModelProvider.getChatModel();

        Scanner sc = new Scanner(System.in);
        System.out.println("Chat iniciado. Escribe 'salir' para terminar.");

        // 2. Leer la primera pregunta
        System.out.print("Tú: ");
        String pregunta = sc.nextLine();

        // 3. Bucle: mientras no escriba "salir"
        while (!pregunta.equalsIgnoreCase("salir")) {
            if (!pregunta.isBlank()) {
                long inicio = System.currentTimeMillis();
                String respuesta = modelo.chat(pregunta);          // enviar al modelo
                long tiempo = System.currentTimeMillis() - inicio;
                System.out.println("IA [" + tiempo + " ms]: " + respuesta);
            }
            // leer la siguiente pregunta
            System.out.print("Tú: ");
            pregunta = sc.nextLine();
        }

        // 4. Fin
        System.out.println("¡Hasta luego!");
        sc.close();
    }
}