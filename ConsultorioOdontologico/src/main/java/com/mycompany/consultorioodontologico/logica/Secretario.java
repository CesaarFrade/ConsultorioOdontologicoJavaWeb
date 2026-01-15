/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.consultorioodontologico.logica;

import java.time.LocalDate;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.OneToOne;

/**
 *
 * @author César
 */
@Entity
public class Secretario extends Persona{
    //Atributos
    private String sector;
    @OneToOne
    private Usuario usuario;
    
    //Constructores

    public Secretario(String sector, Usuario usuario, int idPersona, String nombre, String apellidos, String sexo, String telefono, String direccion, Date fechaNac) {
        super(idPersona, nombre, apellidos, sexo, telefono, direccion, fechaNac);
        this.sector = sector;
        this.usuario = usuario;
    }

    public Secretario() {
    }
    
    //Getters y Setters
    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
