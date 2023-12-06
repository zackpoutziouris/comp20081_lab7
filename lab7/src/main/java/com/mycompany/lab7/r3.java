/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab7;

import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author ntu-user
 */
public class r3 {
    
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        OUTER:
        while (true) {
            System.out.println("Enter what operation you want to perform from: Create, Update, Delete or Stop to terminate");
            String userInput = scanner.nextLine();
            
            switch (userInput) {
                case "Create" -> {
                    Scanner scanner2 = new Scanner(System.in);
                    System.out.println("Enter a file name (.txt is added automatically): ");
                    String fileName = scanner2.nextLine();
                    
                    String directoryPath = "/home/ntu-user/App/";
                    File directory = new File(directoryPath);
                    File myObj = new File(directory, fileName + ".txt");
                    
                    if (!directory.exists()) {
                        directory.mkdirs();
                    }
                    
                    myObj.createNewFile();
                    
                    try (FileWriter myWriter = new FileWriter(myObj)) {
                        Scanner scanner3 = new Scanner(System.in);
                        System.out.println("Enter content to enter in the file you created or enter nothing to just have an empty file: ");
                        String fileContent = scanner3.nextLine();
                        myWriter.write(fileContent);
                    }
                }

                case "Update" -> {
                }
                case "Delete" -> {
                }
                case "Stop" -> {
                    break OUTER;
                }
                default -> System.out.println("Unrecognised command entered, it has to be Create, Update, Delete or Stop. You entered: " + userInput);
            }

        }
      
    }
    
}
