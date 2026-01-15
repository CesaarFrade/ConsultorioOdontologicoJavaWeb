/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.consultorioodontologico.logica;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

/**
 *
 * @author César
 */
@Entity
public class Odontologo extends Persona implements Serializable{
    //Atributos
    private String especialidad;
    @OneToMany(mappedBy = "odontologo")
    private ArrayList<Turno> turnos;
    @OneToOne
    private Horario horario;
    @OneToOne
    private Usuario usuario;
    
    
    //Constructores
    public Odontologo(String especialidad, ArrayList<Turno> turnos, Horario horario, Usuario usuario, int idPersona, String nombre, String apellidos, String sexo, String telefono, String direccion, Date fechaNac) {
        super(idPersona, nombre, apellidos, sexo, telefono, direccion, fechaNac);
        this.especialidad = especialidad;
        this.turnos = turnos;
        this.horario = horario;
        this.usuario = usuario;
    }

    public Odontologo() {
    }
    
    //Getters y Setters
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public ArrayList<Turno> getTurnos() {
        return turnos;
    }

    public void setTurnos(ArrayList<Turno> turnos) {
        this.turnos = turnos;
    }

    public Horario getHorario() {
        return horario;
    }

    public void setHorario(Horario horario) {
        this.horario = horario;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
