import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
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
public class RellenarTablaInventarioMotos {
    public void mostrarStockyPropietarios(JTable tabla) {
        Conexion conexion = new Conexion();

        try {
            Connection con = conexion.conectar();
            String sql = """
                SELECT 
                    Mot.MotVin AS Vin,
                    Mot.MotReferencia AS Referencia,
                    Mot.MotColor AS Color,
                    Mot.MotModelo AS Modelo,
                    Mot.MotClasificacion AS Clasificacion,
                    Mot.MotMarca AS Marca,
                    Mot.MotPrecio AS Precio,
                    Mot.MotPrecioPapeles AS PrecioPapeles,     
                    Inv.InvId AS InventarioId,
                    Inv.InvFechaIngreso AS FechaIngreso,
                    Ven.VenFecha AS FechaVenta,
                    CASE 
                        WHEN Ven.VenId IS NOT NULL THEN 'Vendida'
                        ELSE 'Disponible'
                    END AS EstadoMoto
                FROM TblMoto Mot
                INNER JOIN TblInventario Inv ON Mot.InvId = Inv.InvId
                LEFT JOIN TblVenta Ven ON Ven.MotVin = Mot.MotVin
                LEFT JOIN TblCliente Cli ON Ven.CliCedula = Cli.CliCedula;
            """;

            PreparedStatement pps = con.prepareStatement(sql);
            ResultSet rs = pps.executeQuery();

            DefaultTableModel modelo = new DefaultTableModel();
            modelo.addColumn("Vin");
            modelo.addColumn("Referencia");
            modelo.addColumn("Color");
            modelo.addColumn("Modelo");
            modelo.addColumn("Clasificación");
            modelo.addColumn("Marca");
            modelo.addColumn("Precio");
            modelo.addColumn("Precio con Papeles");
            modelo.addColumn("Id de Inventario");
            modelo.addColumn("Fecha de Ingreso");
            modelo.addColumn("Estado de la Moto");

            while (rs.next()) {
                Object[] fila = new Object[11];
                fila[0] = rs.getString("Vin");
                fila[1] = rs.getString("Referencia");
                fila[2] = rs.getString("Color");
                fila[3] = rs.getInt("Modelo");
                fila[4] = rs.getString("Clasificacion");
                fila[5] = rs.getString("Marca");
                fila[6] = rs.getString("Precio");
                fila[7] = rs.getString("PrecioPapeles");
                fila[8] = rs.getString("InventarioId");
                fila[9] = rs.getDate("FechaIngreso");
                fila[10] = rs.getString("EstadoMoto");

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
