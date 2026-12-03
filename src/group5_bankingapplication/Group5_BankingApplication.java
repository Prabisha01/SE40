/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package group5_bankingapplication;

import controller.SignupController;
import database.MySqlConnection;
import view.SignUp;



/**
 *
 * @author User
 */
public class Group5_BankingApplication {
    public static void main(String[] args) {
    /**
     * @param args the command line arguments
     */
   SignUp signupForm = new  SignUp();                 
        SignupController controller= new SignupController(signupForm);  
        controller.open();
 
    }
}
