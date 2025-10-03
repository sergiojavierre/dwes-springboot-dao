package com.cpifppiramide.demo.controller;

import com.cpifppiramide.demo.dao.DAOFactory;
import com.cpifppiramide.demo.entidades.Cliente;
import com.cpifppiramide.demo.entidades.Peluche;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class PelucheController {

    @GetMapping("/peluches")
    public String getPeluches(){
        List<Cliente> clientes = DAOFactory.getInstance().getDaoClientes().getClientes();
        System.out.println(clientes);
        return "peluches";
    }

    @GetMapping("/peluches/nuevo")
    public String pelucheNuevo(){
        return "pelucheNuevo";
    }

    @PostMapping("/peluches/registrar")
    public String registrar(
            @RequestParam String cliente,
            @RequestParam String peluche
    ){
        Peluche pelucheNuevo = new Peluche(peluche);
        Cliente encontrado = DAOFactory.getInstance().getDaoClientes().busca(cliente);
        if(encontrado != null){
            DAOFactory.getInstance().getDaoPeluches().add(pelucheNuevo, encontrado);
        }
        return "redirect:/clientes";
    }

}
