package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter story name please: ");
        String fileName = scanner.nextLine();
        scanner.close();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            int lineNumber = 1;

            while ((line = reader.readLine()) != null) {
                System.out.println(lineNumber + ". " + line);
                lineNumber++;
            }

        } catch (IOException e) {
            System.out.println("Error: Couldn't find the file \"" + fileName + "\"");
            System.out.println("Make sure file is your project folder and try again. ");
        }//have to type out the story EXACTLY as the file name with the .txt at the end too
    }
}