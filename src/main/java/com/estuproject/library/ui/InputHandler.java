package com.estuproject.library.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InputHandler {

    private final Scanner scanner;

    public InputHandler() {
        this.scanner = new Scanner(System.in);
    }

    public String readString(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    public int readInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException exception) {
                System.out.println("Invalid number. Please enter a valid integer.");
            }
        }
    }

    public int readMenuChoice(String message) {
        return readInt(message);
    }

    public List<String> readLimitedStringList(String title, int maxCount) {
        List<String> values = new ArrayList<>();

        System.out.println(title);
        System.out.println("You can enter up to " + maxCount + " values.");
        System.out.println("Leave empty and press Enter to finish.");

        while (values.size() < maxCount) {
            String value = readString("Value " + (values.size() + 1) + ": ");

            if (value.isBlank()) {
                break;
            }

            values.add(value);
        }

        return values;
    }
}