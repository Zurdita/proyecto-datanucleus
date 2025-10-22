package com.ifes.dominio;

import repositorio.IRepositorio;
import repositorio.Repositorio;
import com.ifes.dominio.Persona;

public class App {
    public static void main(String[] args) {
        IRepositorio<Persona> repositorio= new Repositorio<Persona>("mysql");
        repositorio.guardar(new Persona("Juan","Perez",47188273));
    }
} 

