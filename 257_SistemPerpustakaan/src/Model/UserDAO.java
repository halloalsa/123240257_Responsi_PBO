/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import Util.DatabaseConnection;

/**
 *
 * @author ASUS
 */

public class UserDAO {

    Connection conn;

    public UserDAO() {
        conn = DatabaseConnection.getConnection();
    }

    // =====================
    // REGISTER
    // =====================

    public boolean register(User user) {

        try {

            // cek username
            String checkQuery =
                    "SELECT * FROM users WHERE username=?";

            PreparedStatement check =
                    conn.prepareStatement(checkQuery);

            check.setString(1, user.getUsername());

            ResultSet rs = check.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "Username sudah digunakan!"
                );

                return false;
            }

            // insert user
            String query =
                    "INSERT INTO users "
                    + "(nama_lengkap, username, password) "
                    + "VALUES (?, ?, ?)";

            PreparedStatement ps =
                    conn.prepareStatement(query);

            ps.setString(1, user.getNamaLengkap());
            ps.setString(2, user.getUsername());
            ps.setString(3, user.getPassword());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println(
                    "Register gagal : "
                    + e.getMessage()
            );

            return false;
        }
    }

    // =====================
    // LOGIN
    // =====================

    public User login(String username,
                      String password) {

        try {

            String query =
                    "SELECT * FROM users "
                    + "WHERE username=? "
                    + "AND password=?";

            PreparedStatement ps =
                    conn.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                User user = new User();

                user.setId(
                        rs.getInt("id")
                );

                user.setNamaLengkap(
                        rs.getString("nama_lengkap")
                );

                user.setUsername(
                        rs.getString("username")
                );

                user.setPassword(
                        rs.getString("password")
                );

                return user;
            }

        } catch (SQLException e) {

            System.out.println(
                    "Login gagal : "
                    + e.getMessage()
            );
        }

        return null;
    }
}
