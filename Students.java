/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jdbc;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Date;

/**
 *
 * @author anami
 */
public class Students {

public void getALL() throws ClassNotFoundException 
{
try{
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection conn= DriverManager.getConnection("jdbc:mysql://localhost:3306/sample","root","MYSQL@2024");
    Statement stm=conn.createStatement();
    String Query="SELECT firstName, lastName, email " + "FROM employees";
    ResultSet rs=stm.executeQuery(Query);
    
    while (rs.next())
    {
        System.out.println(rs.getString("firstName") + "\t"+
                           rs.getString("lastName") + "\t" +
                           rs.getString("email") 
                );
    }
  conn.close();  
}
catch(SQLException e){System.out.println(e.getMessage());}
}
 
public void changeEmail(int id , String email) throws ClassNotFoundException
{
try{
    
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection conn= DriverManager.getConnection("jdbc:mysql://localhost:3306/sample","root","MYSQL@2024");
    String Query= "UPDATE employees "
                    + "SET email = ?"
                    + "WHERE employeeNumber = ?";
    PreparedStatement pstm= conn.prepareStatement(Query);
    pstm.setString(1, email);
    pstm.setInt(2, id);
    
    int rowAffected =pstm.executeUpdate();
    System.out.println("Row affected:" +" " + rowAffected );
    conn.close();
    
}catch(SQLException e){System.out.println(e.getMessage());}

} 

public void createTable() throws ClassNotFoundException
{
    try{
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/sample", "root", "MYSQL@2024");
    Statement stm=conn.createStatement();
    String query ="CREATE TABLE STUDENT (SID int(3),SNAME varchar(200),SEMAIL varchar(200))";
    stm.execute(query);
        System.out.println("table created successfully");
    conn.close();
    }catch(SQLException e){System.out.println(e.getMessage());}
    
}


public void insertData(int SID, String SNAME, String SEMAIL) throws ClassNotFoundException
{
try{
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/sample", "root", "MYSQL@2024");
    String query =" INSERT INTO STUDENT (SID,SNAME,SEMAIL) VALUES (?,?,?)";
    PreparedStatement pstm= conn.prepareStatement(query);
    pstm.setInt(1,SID);
    pstm.setString(2,SNAME);
    pstm.setString(3, SEMAIL);
   int rowAffected = pstm.executeUpdate();
   System.out.println("Row affected:" +" " + rowAffected );
   System.out.println("Data inserted successfully");
     conn.close();
    }catch(SQLException e){System.out.println(e.getMessage());}
    

}
}

        
