package com.cpifppiramide.demo.dao.clientes;

import com.cpifppiramide.demo.dao.DBConnector;
import com.cpifppiramide.demo.entidades.Cliente;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOClientesMySQL implements DAOClientes {
    @Override
    public List<Cliente> getClientes() {
        List<Cliente> clientes = new ArrayList<>();
        String query = "select * from usuarios";
        try {
            PreparedStatement statement = DBConnector.getInstance().prepareStatement(query);
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                Cliente cliente = new Cliente(rs.getString("alias"), rs.getString("password"));
                clientes.add(cliente);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return clientes;
    }

    @Override
    public void guarda(Cliente cliente) {
        try {
            String query = "insert into clientes values (?, ?)";
            PreparedStatement statement = DBConnector.getInstance().prepareStatement(query);
            statement.setString(0,cliente.getAlias());
            statement.setString(1, cliente.getPassword());
            statement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Cliente busca(String alias) {
        String query = "select * from usuarios where alias = ?";
        try {
            PreparedStatement statement = DBConnector.getInstance().prepareStatement(query);
            statement.setString(0, alias);
            ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                return new Cliente(rs.getString("alias"), rs.getString("password"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}
