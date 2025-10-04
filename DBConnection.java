/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.zero_hunger_app;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author Saakshi18
 */
public class DBConnection {
private static final String URL = "jdbc:postgresql://localhost:5432/zerohunger"; 
    private static final String USER = "postgres";
    private static final String PASSWORD = "abc123";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }    
}
