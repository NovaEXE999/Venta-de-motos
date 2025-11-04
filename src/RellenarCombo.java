
import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Eritck
 */
//Paso 1 para alimentar un combo box desde la bd
public class RellenarCombo {
    public void RellenarCombo(String tabla, String valor, JComboBox combo){
       Conexion conexion1; //Variable tipo conexion
       conexion1 = new Conexion(); // conexion a la bd

       try{
           Connection Reconectar; //Conector
           Reconectar = conexion1.conectar();//Llamar la funcion Conectar
           PreparedStatement pps;
           String sql;
          
           sql = "SELECT * FROM " + tabla;
           pps = Reconectar.prepareStatement(sql);
           
           ResultSet rs = pps.executeQuery(sql);
           
           while(rs.next()){
               combo.addItem(rs.getString(valor));
           }

        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, "ERROR" + e.toString());  
        }
    }
}
