package belajardb;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
public class koneksi {
    private static Connection conn;
    public static Connection getConnection(){
        if (conn == null) {
            try {
                String url = "jdbc:mysql://localhost:3306/mik3c";
                String user = "root";
                String pass = "";
                
                conn = DriverManager.getConnection(url, user, pass);
                System.out.println("Berhasil Login");
                
            } catch (Exception e) {
                System.out.println("Gagal Koneksi: " + e.getMessage());
            }
        }
        return conn;
    }
}
