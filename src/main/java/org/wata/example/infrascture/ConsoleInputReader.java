package org.wata.example.infrascture;

import java.util.Scanner;

public class ConsoleInputReader {
    private final Scanner scanner;

    public ConsoleInputReader() {
        this.scanner = new Scanner(System.in);
    }

    public String readLine() {
        return scanner.nextLine();
    }

    public int readInt() {
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.println("Please enter a valid number:");
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // Consume the newline
        return value;
    }

    public void close() {
        scanner.close();
    }
}
