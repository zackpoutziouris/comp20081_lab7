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

public class Ex6 {

    public static void main(String[] args) {
        File myObj = new File("Ex6.txt");
        System.out.println(myObj.getName());
        System.out.println(myObj.getAbsolutePath());
        System.out.println(myObj.canWrite());
        System.out.println(myObj.canRead());
        System.out.println(myObj.length());
    }
}
