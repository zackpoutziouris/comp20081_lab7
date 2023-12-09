/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab7;

import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

/**
 *
 * @author ntu-user
 */
public class r3 {
    
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Enter the operation you want to perform from: create, update, delete, read or exit to terminate");
            String userInput = scanner.nextLine();

            switch (userInput) {
                case "create" -> {
                    createFile();
                }
                case "update" -> {
                    updateFile();
                }
                case "delete" -> {
                    deleteFile();
                }
                case "read" -> {
                    readFile();
                }
                case "exit" -> {
                    return;
                }
                default -> {
                    System.out.println("Unrecognized command. Please enter Create, Update, Delete, or Stop.");
                }
            }
        }
    }

    private static void createFile() throws IOException { // method to create a file
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a file name (.txt added automatically): ");
        String fileName = scanner.nextLine();

        String directoryPath = "/home/ntu-user/App/";
        File baseDirectory = new File(directoryPath);
        
        File myObj = new File(baseDirectory, fileName + ".txt");

        if (!baseDirectory.exists()) {
            baseDirectory.mkdirs();
        }

        myObj.createNewFile();

        try (FileWriter myWriter = new FileWriter(myObj)) {
            Scanner scanner2 = new Scanner(System.in);
            System.out.println("Enter content to enter in the file you created or enter nothing to just have an empty file: ");
            String fileContent = scanner2.nextLine();
            myWriter.write(fileContent);
        }
    }

    private static void updateFile() throws IOException { // method to update a file
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the file name to update (.txt added automatically): ");
        String updateFileName = scanner.nextLine();

        String directoryPath = "/home/ntu-user/App/";
        File baseDirectory = new File(directoryPath);
        
        File fileToUpdate = new File(baseDirectory, updateFileName + ".txt");

        if (fileToUpdate.exists()) {
            try (FileWriter myWriter = new FileWriter(fileToUpdate, true)) {
                Scanner scanner2 = new Scanner(System.in);
                System.out.println("Enter new content to append in the file: ");
                String newContent = scanner2.nextLine();
                myWriter.write(newContent);
                System.out.println("File updated successfully.");
            }
        } else {
            System.out.println("File not found. Unable to update.");
        }
    }

    private static void deleteFile() { // method to delete a file
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the file name to delete (.txt added automatically): ");
        String deleteFileName = scanner.nextLine();

        String directoryPath = "/home/ntu-user/App/";
        File baseDirectory = new File(directoryPath);
        
        File fileToDelete = new File(baseDirectory, deleteFileName + ".txt");

        if (fileToDelete.exists()) {
            if (fileToDelete.delete()) {
                System.out.println("File deleted successfully.");
            } else {
                System.out.println("Unable to delete the file.");
            }
        } else {
            System.out.println("File not found. Unable to delete.");
        }
    }
    
    private static void readFile() { // method to read a file
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the file name to read (.txt added automatically): ");
        String readFileName = scanner.nextLine();

        String directoryPath = "/home/ntu-user/App/";
        File baseDirectory = new File(directoryPath);
        
        File fileToRead = new File(baseDirectory, readFileName + ".txt");

        if (fileToRead.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(fileToRead))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            } catch (IOException e) {
                System.out.println("Error reading the file: " + e.getMessage());
            }
        } else {
            System.out.println("File not found. Unable to read.");
        }
    }
    
}
