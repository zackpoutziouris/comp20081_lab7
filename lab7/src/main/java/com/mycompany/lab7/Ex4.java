/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab7;

/**
 *
 * @author ntu-user
 */
import java.io.FileWriter;   // Import the FileWriter class
import java.io.IOException;  // Import the IOException class to handle errors

public class Ex4 {

    public static void main(String[] args) throws IOException {
       FileWriter myWriter = new FileWriter("Ex4.txt");
       myWriter.write("I have written to Ex4.txt");
       myWriter.close();
    }
}
