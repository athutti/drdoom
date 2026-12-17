
package com.example;

import java.io.FileWriter;
import java.io.IOException;

public class App {

    public static void main(String[] args) {

        String filePath = "generated.txt";

        try (FileWriter writer = new FileWriter(filePath)) {

            writer.write("Hello! File created using Maven application.");
            
            System.out.println("File created successfully: " + filePath);

        } catch (IOException e) {
            System.out.println("Error creating file: " + e.getMessage());
        }
    }
}
