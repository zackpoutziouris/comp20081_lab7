/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab7;

/**
 *
 * @author ntu-user
 */
import java.io.File;  // Import the File class

public class Ex7 {

    public static void main(String[] args) {
        File myObj = new File("Ex7.txt");
        System.out.println("Ex7.txt created successfully");
        myObj.delete();
        System.out.println("Ex7.txt deleted successfully");
    }
}
