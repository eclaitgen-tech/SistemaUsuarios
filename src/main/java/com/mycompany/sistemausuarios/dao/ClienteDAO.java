package com.mycompany.sistemausuarios.dao;

import com.mycompany.sistemausuarios.conexion.Conexion;
import com.mycompany.sistemausuarios.modelo.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    // Guardar cliente
    public void guardar(Cliente cliente) {

        String sql = "INSERT INTO cliente(nombre, correo, telefono) VALUES (?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getCorreo());
            ps.setString(3, cliente.getTelefono());

            ps.executeUpdate();

            System.out.println("Cliente guardado correctamente.");

        } catch (SQLException e) {

            System.out.println("Error al guardar: " + e.getMessage());

        }
    }

    // Listar clientes
    public List<Cliente> listar() {

        List<Cliente> lista = new ArrayList<>();

        String sql = "SELECT * FROM cliente";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Cliente cliente = new Cliente();

                cliente.setId(rs.getInt("id"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setCorreo(rs.getString("correo"));
                cliente.setTelefono(rs.getString("telefono"));

                lista.add(cliente);
            }

        } catch (SQLException e) {

            System.out.println("Error al listar: " + e.getMessage());

        }

        return lista;
    }

    // Actualizar cliente
    public void actualizar(Cliente cliente) {

        String sql = "UPDATE cliente SET nombre=?, correo=?, telefono=? WHERE id=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getCorreo());
            ps.setString(3, cliente.getTelefono());
            ps.setInt(4, cliente.getId());

            ps.executeUpdate();

            System.out.println("Cliente actualizado correctamente.");

        } catch (SQLException e) {

            System.out.println("Error al actualizar: " + e.getMessage());

        }
    }

}