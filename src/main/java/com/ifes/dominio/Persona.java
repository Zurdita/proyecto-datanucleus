package com.ifes.dominio;

import javax.jdo.annotations.*;

@PersistenceCapable(table = "persona") // Nombre de tabla explícito
public class Persona {

    @PrimaryKey
    @Persistent(valueStrategy = IdGeneratorStrategy.IDENTITY)
    private int id;

    @Persistent
    private String nombre;

    @Persistent
    private String apellido;

    @Persistent
    private int documento;

    @Persistent
    private String colorDeOjos; // si querés que se guarde

    //public Persona() {} // obligatorio: constructor vacío

    public Persona(String nombre, String apellido, int documento) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.documento = documento;
        
    }

    // Getters y Setters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public int getDocumento() { return documento; }
    public void setDocumento(int documento) { this.documento = documento; }
    public String getColorDeOjos() { return colorDeOjos; }
    public void setColorDeOjos(String colorDeOjos) { this.colorDeOjos = colorDeOjos; }
}
