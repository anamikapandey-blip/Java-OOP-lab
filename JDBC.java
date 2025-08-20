/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jdbc;

import java.sql.Date;

/**
 *
 * @author anami
 */
public class JDBC {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws ClassNotFoundException {
        
        Students st =new Students();
       // st.getALL();
      //st.changeEmail(1002, "murp@classicmodelcars.com");
      //st.getALL();
      
     //st.createTable();
     st.insertData(1, "smith", "smith@gmail.com");
        // TODO code application logic here
    }
    
}
