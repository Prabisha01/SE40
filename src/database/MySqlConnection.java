/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import java.sql.Connection;
import java.sql.*;
/**
 *
 * @author User
 */
public class MySqlConnection implements DatabaseConnection{

    @Override
    public Connection openConnection() {
       try{
           String database = "bankingapplication";
           String username = "root";
           String password = "1436";
           Connection connection;
           connection = DriverManager.getConnection(
           "jdbc:mysql://localhost:3306/" +database, username, password);
           if (connection == null){
               System.out.println("not connection");
           }else{
               System.out.println("connection successful");
               
           }
           return connection;
       }catch(Exception e){
           System.out.print(e);
       }
        return null;
    }

    @Override
    public void closeConnection(Connection conn) {
       try{
           if( conn != null && !conn.isClosed()){
               conn.close();
           }
           
       }catch(Exception e){
           System.out.print(e);
       }
    }
    
}
