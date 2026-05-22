/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class koneksi {
    private static Connection connection;
    public static Connection getConnection() {
    if (connection == null){
        try{
            String url = "jdbc:mysql://localhost:3306/karyawan_db";
             String user = "root";
               String password = "";
               
               DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
               connection = DriverManager.getConnection(url, user, password);
               System.out.println("Koneksi Database Berhasil");
        } catch(SQLException e){
                                    System.err.println("Koneksi database gagal :" + e.getMessage());
                                }
    }
        return connection;
    }
}
