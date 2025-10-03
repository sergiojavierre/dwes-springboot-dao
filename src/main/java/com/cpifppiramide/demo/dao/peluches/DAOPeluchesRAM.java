package com.cpifppiramide.demo.dao.peluches;

import com.cpifppiramide.demo.entidades.Cliente;
import com.cpifppiramide.demo.entidades.Peluche;

public class DAOPeluchesRAM implements DAOPeluches{

    @Override
    public void add(Peluche peluche, Cliente cliente) {
        cliente.add(peluche);
    }
}
