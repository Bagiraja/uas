/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uass;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.PreparedStatement;

/**
 *
 * @author ASUS
 */
public class pasien {
    public int id;
    public String nama;
    public int noAntrian;
    public String keluhan;
    public String status;
    public Connection connection;
    
    public void create(){
     String query = "INSERT INTO pasien (nama, no_antrian, keluhan, status) VALUES ('"
        + this.nama + "',"
        + this.noAntrian + ",'"
        + this.keluhan + "','"
        + this.status + "')";
        
        
        try {
            Statement stmt = connection.createStatement();
            stmt.executeUpdate(query);
            System.out.println("New Pasien");
        } catch (SQLException ex) {
            System.getLogger(pasien.class.getName()).log(System.Logger.Level.ERROR,(String) null, ex);
        }
    }
    
    public ResultSet getpasien(){
        String query = "SELECT * FROM pasien";
         ResultSet rs = null;
        try {
            Statement stmt = connection.createStatement();
            rs = stmt.executeQuery(query);
        } catch (SQLException ex) {
            System.getLogger(pasien.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return rs;
    }
     public ResultSet getpasien(String keyword){
       String query = "SELECT * FROM pasien WHERE nama LIKE '%" + keyword + "%'";
       ResultSet rs = null;
        try {
            Statement stmt = connection.createStatement();
            rs = stmt.executeQuery(query);
        } catch (SQLException ex) {
            System.getLogger(pasien.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return rs;
   }
     
   public ResultSet getpasein(){
    String query = "SELECT * FROM pasien WHERE status = 'SelesaikanPembayaran' ";
    ResultSet rs = null;
    
        try {
            Statement stmt = connection.createStatement();
            rs = stmt.executeQuery(query);
        } catch (SQLException ex) {
                 System.getLogger(pasien.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return rs;
    
}
   
   public void updateStatus(int id, String status) {
    String query = "UPDATE pasien SET status = ? WHERE id = ?";
    try {
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setString(1, status);
        stmt.setInt(2, id);
        stmt.executeUpdate();
        System.out.println("Status pasien berhasil diupdate");
    } catch (SQLException ex) {
        System.getLogger(pasien.class.getName()).log(System.Logger.Level.ERROR,(String) null, ex);
    }
}
    
   public void delete(){
       String query = "DELETE FROM pasien WHERE id = "+ this.id;
       
         try {
            Statement stmt = connection.createStatement();
            stmt.executeUpdate(query);
            System.out.println("Pasien berhasil dihapus ");
        } catch (SQLException ex) {
            System.getLogger(pasien.class.getName()).log(System.Logger.Level.ERROR,(String) null, ex);
        }
   }
   
   public void update(){
      String query = "UPDATE pasien" +" SET nama = ?, no_antrian = ?, keluhan = ?, status =?  "+ "WHERE id = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, this.nama);
            stmt.setInt(2, noAntrian);
            stmt.setString(3, this.keluhan);
            stmt.setString(4, this.status);
            stmt.setInt(5, this.id);
            stmt.executeUpdate();
        } catch (SQLException ex) {
           System.getLogger(pasien.class.getName()).log(System.Logger.Level.ERROR,(String) null, ex);
        }
      
   }
   
   public static void execute(String sql){
        try {
            database.openConnection();
            Statement stmt = database.connection.createStatement();
            stmt.executeUpdate(sql);
        } catch (SQLException ex) {
System.out.println("Error execute: " + ex.getMessage());
        }
   }
   
   public int getNextAntrian() {
    String query = "SELECT MAX(no_antrian) + 1 AS next FROM pasien";
    try {
        Statement stmt = connection.createStatement();
        ResultSet rs = stmt.executeQuery(query);
        if (rs.next()) {
            return rs.getInt("next"); 
        }
    } catch (SQLException ex) {
        System.out.println("Error getNextAntrian: " + ex.getMessage());
    }
    return 1; 
}
   
//   public int getNextId() {
//    String query = "SELECT MAX(id) + 1 AS next FROM pasien";
//    try {
//        Statement stmt = connection.createStatement();
//        ResultSet rs = stmt.executeQuery(query);
//        if (rs.next()) {
//            return rs.getInt("next");
//        }
//    } catch (SQLException ex) {
//        System.out.println("Error getNextId: " + ex.getMessage());
//    }
//    return 1;
//}
   
}
