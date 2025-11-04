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
//Paso 1 para llenar un jtable desde la base de datos
public class RellenarTablaVentas {
    public void mostrarVentasAgrupadas(JTable tabla) {
        Conexion conexion = new Conexion();

        try {
            Connection con = conexion.conectar();
            String sql = """
                SELECT
                    Ven.VenId AS Idventa,
                    Cli.CliCedula AS CedulaCliente,
                    CONCAT(Cli.CliPrimerNombre, ' ', Cli.CliSegundoNombre, ' ', Cli.CliPrimerApellido, ' ', Cli.CliSegundoApellido) AS NombreCliente,
                    CONCAT(Ase.AsePrimerNombre, ' ', Ase.AseSegundoNombre, ' ', Ase.AsePrimerApellido, ' ', Ase.AseSegundoApellido) AS NombreAsesor,
                    Mot.MotVin AS VinMoto,
                    Mot.MotReferencia AS ReferenciaMoto,
                    Ven.VenPrecio AS PrecioCompra,
                    Ven.VenFecha AS FechaVenta,
                    Ven.VenAgrupadorMotos AS AgrupadorVenta
                FROM TblVenta Ven
                INNER JOIN TblCliente Cli ON Ven.CliCedula = Cli.CliCedula
                INNER JOIN TblAsesor Ase ON Ven.AseCedula = Ase.AseCedula
                INNER JOIN TblMoto Mot ON Ven.MotVin = Mot.MotVin
                GROUP BY Ven.VenAgrupadorMotos, Cli.CliCedula, NombreCliente, NombreAsesor, Mot.MotReferencia, Ven.VenPrecio, Ven.VenFecha
            """;

            PreparedStatement pps = con.prepareStatement(sql);
            ResultSet rs = pps.executeQuery();

            DefaultTableModel modelo = new DefaultTableModel();
            modelo.addColumn("Id Venta");
            modelo.addColumn("Cédula Cliente");
            modelo.addColumn("Nombre Cliente");
            modelo.addColumn("Nombre Asesor");
            modelo.addColumn("Vin Moto");
            modelo.addColumn("Referencia Moto");
            modelo.addColumn("Precio Compra");
            modelo.addColumn("Fecha Venta");
            modelo.addColumn("Agrupador Venta");

            while (rs.next()) {
                Object[] fila = new Object[9];
                fila[0] = rs.getString("Idventa");
                fila[1] = rs.getString("CedulaCliente");
                fila[2] = rs.getString("NombreCliente");
                fila[3] = rs.getString("NombreAsesor");
                fila[4] = rs.getString("VinMoto");
                fila[5] = rs.getString("ReferenciaMoto");
                fila[6] = rs.getBigDecimal("PrecioCompra");
                fila[7] = rs.getDate("FechaVenta");
                fila[8] = rs.getString("AgrupadorVenta");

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
