/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab7;

/**
 *
 * @author ntu-user
 */
import java.io.File;

public class Ex8 {

    public static void main(String[] args) {
        File myObj = new File("Ex8.txt");
        myObj.mkdir();
        System.out.println("Ex8.txt directory created successfully");
        myObj.delete();
        System.out.println("Ex8.txt directory deleted successfully");
    }
}
