/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProjectDL;
import java.sql.*;

/**
 *
 * @author DELL
 */
public class ConnectionSQL {
     public static Connection getCon(){
         
         try{
             Class.forName("com.mysql.cj.jdbc.Driver");
             Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/digital_library","root","root");
             return con;
         }
         catch(ClassNotFoundException | SQLException e){
             System.out.println(e);
             return null;
         }
     }   
}
