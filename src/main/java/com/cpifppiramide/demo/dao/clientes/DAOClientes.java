package com.cpifppiramide.demo.dao.clientes;

import com.cpifppiramide.demo.entidades.Cliente;

import java.util.List;

public interface DAOClientes {

    public List<Cliente> getClientes();
    public void guarda(Cliente cliente);
    public Cliente busca(String alias);

}
