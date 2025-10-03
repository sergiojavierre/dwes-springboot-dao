package com.cpifppiramide.demo.dao.clientes;

import com.cpifppiramide.demo.entidades.Cliente;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DAOClientesRAM implements DAOClientes{

    private List<Cliente> clientes;

    public DAOClientesRAM(){
        this.clientes = new ArrayList<>();
    }

    @Override
    public List<Cliente> getClientes() {
        return this.clientes;
    }

    @Override
    public void guarda(Cliente cliente) {
        this.clientes.add(cliente);
    }

    @Override
    public Cliente busca(String alias) {
        /*
        Cliente encontrado = null;
        for (Cliente c: clientes){
            if(c.getAlias().equals(cliente)){
                encontrado = c;
                break;
            }
        }
         */
        //otra forma con stream
        Optional<Cliente> optional = this.clientes.stream().filter(cliente -> cliente.getAlias().equals(alias)).findFirst();
        return optional.orElse(null);
    }


}
