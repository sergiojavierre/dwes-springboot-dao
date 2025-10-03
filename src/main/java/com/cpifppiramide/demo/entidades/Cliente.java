package com.cpifppiramide.demo.entidades;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private final String alias, password;
    private List<Peluche> peluches;

    public Cliente(String alias, String password) {
        this.alias = alias;
        this.password = password;
        this.peluches = new ArrayList<>();
    }

    public String getAlias() {
        return alias;
    }

    public String getPassword() {
        return password;
    }

    public void add(Peluche peluche){
        this.peluches.add(peluche);
    }

    public List<Peluche> getPeluches(){
        return this.peluches;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "alias='" + alias + '\'' +
                ", password='" + password + '\'' +
                ", peluches=" + peluches +
                '}';
    }
}
