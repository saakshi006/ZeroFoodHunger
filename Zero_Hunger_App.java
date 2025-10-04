/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.zero_hunger_app;
import java.sql.Connection;
import javax.swing.SwingUtilities;
/**
 *
 * @author Saakshi18
 */
public class Zero_Hunger_App {

    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();

SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}
