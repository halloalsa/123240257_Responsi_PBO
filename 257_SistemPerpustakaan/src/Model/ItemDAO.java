/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import Util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
/**
 *
 * @author ASUS
 */

public class ItemDAO {

    Connection conn;

    public ItemDAO() {
        conn = DatabaseConnection.getConnection();
    }

    public ResultSet getAllItems() {

        try {

            String query =
                    "SELECT * FROM items";

            PreparedStatement ps =
                    conn.prepareStatement(query);

            return ps.executeQuery();

        } catch (SQLException e) {

            System.out.println(e.getMessage());

            return null;
        }
    }

    public boolean insertItem(
            String tipe,
            String judul,
            int tahun,
            String pengarang,
            String isbn,
            String edisi,
            String penerbit
    ) {

        try {

            String query =
                    "INSERT INTO items "
                    + "(tipe, judul, tahun_terbit, "
                    + "pengarang, isbn, edisi, penerbit) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps =
                    conn.prepareStatement(query);

            ps.setString(1, tipe);
            ps.setString(2, judul);
            ps.setInt(3, tahun);
            ps.setString(4, pengarang);
            ps.setString(5, isbn);
            ps.setString(6, edisi);
            ps.setString(7, penerbit);

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println(e.getMessage());

            return false;
        }
    }

    public boolean deleteItem(int id) {

        try {

            String query =
                    "DELETE FROM items WHERE id=?";

            PreparedStatement ps =
                    conn.prepareStatement(query);

            ps.setInt(1, id);

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println(e.getMessage());

            return false;
        }
    }

    public boolean updateItem(
            int id,
            String tipe,
            String judul,
            int tahun,
            String pengarang,
            String isbn,
            String edisi,
            String penerbit
    ) {

        try {

            String query =
                    "UPDATE items SET "
                    + "tipe=?, "
                    + "judul=?, "
                    + "tahun_terbit=?, "
                    + "pengarang=?, "
                    + "isbn=?, "
                    + "edisi=?, "
                    + "penerbit=? "
                    + "WHERE id=?";

            PreparedStatement ps =
                    conn.prepareStatement(query);

            ps.setString(1, tipe);
            ps.setString(2, judul);
            ps.setInt(3, tahun);
            ps.setString(4, pengarang);
            ps.setString(5, isbn);
            ps.setString(6, edisi);
            ps.setString(7, penerbit);
            ps.setInt(8, id);

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println(e.getMessage());

            return false;
        }
    }

    public ResultSet searchItem(String keyword) {

        try {

            String query =
                    "SELECT * FROM items "
                    + "WHERE judul LIKE ?";

            PreparedStatement ps =
                    conn.prepareStatement(query);

            ps.setString(1,
                    "%" + keyword + "%");

            return ps.executeQuery();

        } catch (SQLException e) {

            System.out.println(e.getMessage());

            return null;
        }
    }
}
