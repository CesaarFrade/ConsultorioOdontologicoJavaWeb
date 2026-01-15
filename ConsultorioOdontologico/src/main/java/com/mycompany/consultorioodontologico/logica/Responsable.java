/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.consultorioodontologico.logica;

import java.time.LocalDate;
import java.util.Date;
import javax.persistence.Entity;

/**
 *
 * @author César
 */
@Entity
public class Responsable extends Persona{
    //Atributos
    private String tipoResponsabilidad;
    
    //Constructores
    public Responsable(String tipoResponsabilidad, int idPersona, String nombre, String apellidos, String sexo, String telefono, String direccion, Date fechaNac) {
        super(idPersona, nombre, apellidos, sexo, telefono, direccion, fechaNac);
        this.tipoResponsabilidad = tipoResponsabilidad;
    }

    public Responsable() {
    }
    
    //Getters y Setters
    public String getTipoResponsabilidad() {
        return tipoResponsabilidad;
    }

    public void setTipoResponsabilidad(String tipoResponsabilidad) {
        this.tipoResponsabilidad = tipoResponsabilidad;
    }
}
