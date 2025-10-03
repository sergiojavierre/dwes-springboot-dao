package com.cpifppiramide.demo.controller;

import com.cpifppiramide.demo.dao.DAOFactory;
import com.cpifppiramide.demo.entidades.Cliente;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class ClienteController {


    @GetMapping("/clientes")
    public String getClientes(){
        DAOFactory daoFactory = DAOFactory.getInstance();
        List<Cliente> clientes = daoFactory.getDaoClientes().getClientes();
        System.out.println(clientes);
        return "clientes";
    }

    @GetMapping("/clientes/nuevo")
    public String nuevo(){
        return "nuevo";
    }

    @PostMapping("/clientes/registrar")
    public String registrar(Cliente cliente){
        DAOFactory.getInstance().getDaoClientes().guarda(cliente);
        return "redirect:/clientes";
    }

}
