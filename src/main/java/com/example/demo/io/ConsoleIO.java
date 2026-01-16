package com.example.demo.io;

import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class ConsoleIO {

    private final Scanner sc = new Scanner(System.in);

    public void println(String msg) {
        System.out.println(msg);
    }

    public void print(String msg) {
        System.out.print(msg);
    }

    public int readInt(String prompt) {
        while (true) {
            print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                println("Invalid input. Please enter a valid number.");
            }
        }
    }

    public int readIntInRange(String prompt, int min, int max) {
        while (true) {
            int value = readInt(prompt);
            if (value >= min && value <= max) return value;
            println("Please enter a number between " + min + " and " + max + ".");
        }
    }

    public boolean readYesNo(String prompt) {
        while (true) {
            print(prompt);
            String input = sc.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) return true;
            if (input.equals("n") || input.equals("no")) return false;
            println("Please enter y/n (or yes/no).");
        }
    }
}
