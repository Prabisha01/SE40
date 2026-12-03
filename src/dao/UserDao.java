/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import java.sql.*;
import database.MySqlConnection;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.UserData;

/**
 *
 * @author User
 */
public class UserDao {
    MySqlConnection mysql = new MySqlConnection();
    
    public void signUp(UserData user){
        Connection conn = mysql.openConnection();
        String sql = "Insert into users(username, email, password) values (?,?,?)";
        try (PreparedStatement pstm = conn.prepareStatement(sql)){
            pstm.setString(1, user.getUsername());
                        pstm.setString(2, user.getEmail());
                                    pstm.setString(3, user.getPassword());
          pstm.executeUpdate();
        }catch(Exception e){
            System.out.println("Exception");
        }finally{
        mysql.closeConnection(conn);
    }
    }
    
    
      public boolean checkUser(UserData user){
        Connection conn = mysql.openConnection();
        String sql = "SELECT * FROM users where email = ? or username = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, user.getEmail());
            pstmt.setString(2, user.getUsername());
            ResultSet result = pstmt.executeQuery();
            return result.next();
        } catch (SQLException ex) {
            Logger.getLogger(UserDao.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            mysql.closeConnection(conn);
        }
        return false;
    }
    
}
