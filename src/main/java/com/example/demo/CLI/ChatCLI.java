package com.example.demo.CLI;

import com.example.demo.service.GeminiService;
import com.example.demo.service.OpenAIService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class ChatCLI implements CommandLineRunner {

    private final OpenAIService openAIService;
    private final GeminiService geminiService;

    public ChatCLI(OpenAIService openAIService, GeminiService geminiService) {
        this.openAIService = openAIService;
        this.geminiService = geminiService;
    }

    @Override
    public void run(String... args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Please select 1 for OpenAI and 2 for Gemini");
        System.out.print("option:- ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline

        if (choice != 1 && choice != 2) {
            System.out.println("Invalid option. Exiting...");
            return;
        }

        while (true) {

            System.out.print("\nQ: ");
            String question = scanner.nextLine();

            if (question.equalsIgnoreCase("exit")) {
                System.out.println("goodbye");
                break;
            }

            String response;

            if (choice == 1) {
                response = openAIService.askOpenAI(question);
            } else {
                response = geminiService.askGemini(question);
            }

            System.out.println("A: " + response);
        }
    }
}