/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package belajardb;

/**
 *
 * @author USER
 */
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
public class TampilData {
    public static void main (String args[]){
        try{
            Connection conn = koneksi.getConnection();
            Statement stat = conn.createStatement();
            String sql = "Select * from mahasiswa";
            ResultSet rs = stat.executeQuery(sql);
            
            while (rs.next()){
                String nim = rs.getString("nim");
                String nama = rs.getString("nama");
                String alamat = rs.getString ("alamat");
                String jurusan = rs.getString ("jurusan");
                
                System.out.println(nim + " | " + nama + " | " + alamat + " | " + jurusan);
            }
        } catch (Exception e){
            System.out.println("Terjadi Kesalahan : " + e.getMessage());
        }
    }
}
