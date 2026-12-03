/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author User
 */
public class UserData {
    private int user_id;
    private String password;
    private String username;
    private String email;
    
    public String getPassword(){
        return password;
    }
    public void setPassword(String password){
        this.password = password;
    }
     public String getUsername(){
        return username;
    }
    public void setUsername(String username){
        this.username = username;
    }
     public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }
     public int getUserId(){
        return user_id;
    }
    public void setUserId(int user_id){
        this.user_id = user_id;
    }
      public UserData(String username, String email, String password){
        this.username= username;
        this.email = email;
        this.password = password;
    }
      public UserData(String username, String email){
        this.username= username;
        this.email = email;
        
    }
}
