/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uass;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 *
 * @author ASUS
 */
public class transaksii {
    public int id;
    public int pasienId;
    public String namaPasien;
    public int noAntrian;
    public String keluhan;
    public int totalBayar;
    public int uangPasien;
    public int kembalian;
    public Connection connection;
  
    public void create(){
        String query = "INSERT INTO transaksi (pasien_id, nama_pasien,no_antrian,keluhan,total_bayar,uang_pasien,kembalian)VALUES(?,?,?,?,?,?,?)";
        try {
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setInt(1, this.pasienId);
            stmt.setString(2, this.namaPasien);
            stmt.setInt(3, this.noAntrian);
            stmt.setString(4, this.keluhan);
            stmt.setInt(5, this.totalBayar);
             stmt.setInt(6, this.uangPasien);
              stmt.setInt(7, this.kembalian);
            stmt.executeUpdate();
            System.out.println("Transaksi berhasil disimpan");
            
            
        } catch (SQLException ex) {
            Logger.getLogger(transaksii.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
   public ResultSet gettransaksi(){
       String query = "SELECT * FROM transaksi ";
       ResultSet rs = null;
          try {
            Statement stmt = connection.createStatement();
            rs = stmt.executeQuery(query);
        } catch (SQLException ex) {
            System.getLogger(transaksii.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return rs;
    }
   
    public ResultSet gettransaksi(String keyword){
       String query = "SELECT * FROM transaksi WHERE nama_pasien LIKE '%" + keyword + "%'";
       ResultSet rs = null;
        try {
            Statement stmt = connection.createStatement();
            rs = stmt.executeQuery(query);
        } catch (SQLException ex) {
            System.getLogger(transaksii.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return rs;
   }
}
   
   
   

