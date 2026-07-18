package com.mycompany.sistemausuarios;

import com.mycompany.sistemausuarios.dao.ClienteDAO;
import com.mycompany.sistemausuarios.modelo.Cliente;

public class SistemaUsuarios {

    public static void main(String[] args) {

        Cliente cliente = new Cliente();

        cliente.setId(1);
        cliente.setNombre("Sandra Patricia");
        cliente.setCorreo("sandra@gmail.com");
        cliente.setTelefono("3119876543");

        ClienteDAO dao = new ClienteDAO();

        dao.actualizar(cliente);

    }

}