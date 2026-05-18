/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg257_sistemperpustakaan;

import java.sql.Connection;
import Util.DatabaseConnection;
import View.LoginFrame;

/**
 *
 * @author ASUS
 */

        public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        new LoginFrame().setVisible(true);

        Connection conn =
                DatabaseConnection.getConnection();

        if(conn != null) {

            System.out.println(
                    "Koneksi berhasil!"
            );

        } else {

            System.out.println(
                    "Koneksi gagal!"
            );
        }
    }
}
    
    



