import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.Connection;
import javax.swing.JOptionPane;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Eritck
 */
public class Conexion {
    Connection Rconector = null; //Nombre de la variable
    
    public Connection conectar (){
        try{
            Class.forName("com.mysql.jdbc.Driver");
            Rconector = DriverManager.getConnection("jdbc:mysql://localhost:3306/yazaky","root","");
            JOptionPane.showMessageDialog(null, "Conexion ok.....");
        }
        catch(ClassNotFoundException | SQLException e){
            JOptionPane.showMessageDialog(null, "Error"+e);
        }
        
        return Rconector;
    }
    
}
