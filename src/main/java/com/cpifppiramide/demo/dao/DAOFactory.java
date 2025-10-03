package com.cpifppiramide.demo.dao;

import com.cpifppiramide.demo.dao.clientes.DAOClientes;
import com.cpifppiramide.demo.dao.clientes.DAOClientesRAM;
import com.cpifppiramide.demo.dao.peluches.DAOPeluches;
import com.cpifppiramide.demo.dao.peluches.DAOPeluchesRAM;

public class DAOFactory {

    private static DAOFactory daoFactory;

    private DAOClientes daoClientes;
    private DAOPeluches daoPeluches;

    private DAOFactory(){}

    public static DAOFactory getInstance() {
        if(daoFactory == null){
           daoFactory = new DAOFactory();
        }
        return daoFactory;
    }

    public DAOClientes getDaoClientes(){
        if(this.daoClientes == null){
            this.daoClientes = new DAOClientesRAM();
        }
        return this.daoClientes;
    }

    public DAOPeluches getDaoPeluches(){
        if(this.daoPeluches == null){
            this.daoPeluches = new DAOPeluchesRAM();
        }
        return daoPeluches;
    }

}
