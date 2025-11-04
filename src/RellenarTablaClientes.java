
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Eritck
 */
public class RellenarTablaClientes {
    public void mostrarClientes(JTable tabla) {
        Conexion conexion = new Conexion();

        try {
            Connection con = conexion.conectar();
            String sql = """
                SELECT
                CliCedula,
                CONCAT(CliPrimerNombre, ' ', CliSegundoNombre, ' ', CliPrimerApellido, ' ', CliSegundoApellido) AS NombreCliente,
                CliCorreoElectronico,
                CliTelefono,
                CliDireccion                  
                FROM tblcliente
                """;

            PreparedStatement pps = con.prepareStatement(sql);
            ResultSet rs = pps.executeQuery();

            DefaultTableModel modelo = new DefaultTableModel();
            modelo.addColumn("Cedula");
            modelo.addColumn("Nombre Completo");
            modelo.addColumn("Correo Electrónico");
            modelo.addColumn("Teléfono");
            modelo.addColumn("Dirección");

            while (rs.next()) {
                Object[] fila = new Object[5];
                fila[0] = rs.getString("CliCedula");
                fila[1] = rs.getString("NombreCliente");
                fila[2] = rs.getString("CliCorreoElectronico");
                fila[3] = rs.getString("CliTelefono");
                fila[4] = rs.getString("CliDireccion");

                modelo.addRow(fila);
            }

            tabla.setModel(modelo);
            rs.close();
            pps.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al llenar la tabla: " + e.toString());
        }
    }
}
