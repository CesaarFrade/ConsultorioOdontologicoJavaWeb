/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.consultorioodontologico.logica;

import java.io.Serializable;
import java.time.LocalDate;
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
public class Paciente extends Persona implements Serializable{
    //Atributos
    private String obraSocial;
    private String tipoSangre;
    @OneToOne
    private Responsable responsable;
    @OneToMany(mappedBy = "paciente")
    private ArrayList<Turno> turnos;
    
    //Constructores
    
    //Constructor para personas sin responsable
    public Paciente(String obraSocial, String tipoSangre, ArrayList<Turno> turnos, int idPersona, String nombre, String apellidos, String sexo, String telefono, String direccion, Date fechaNac) {
        super(idPersona, nombre, apellidos, sexo, telefono, direccion, fechaNac);
        this.obraSocial = obraSocial;
        this.tipoSangre = tipoSangre;
        this.turnos = turnos;
    }
    

    //Contructor para personas con responsable

    public Paciente(String obraSocial, String tipoSangre, Responsable responsable, ArrayList<Turno> turnos, int idPersona, String nombre, String apellidos, String sexo, String telefono, String direccion, Date fechaNac) {
        super(idPersona, nombre, apellidos, sexo, telefono, direccion, fechaNac);
        this.obraSocial = obraSocial;
        this.tipoSangre = tipoSangre;
        this.responsable = responsable;
        this.turnos = turnos;
    }
    
    public Paciente() {
    }
    
    //Getters y Setters
    public String getObraSocial() {
        return obraSocial;
    }

    public void setObraSocial(String obraSocial) {
        this.obraSocial = obraSocial;
    }

    public String getTipoSangre() {
        return tipoSangre;
    }

    public void setTipoSangre(String tipoSangre) {
        this.tipoSangre = tipoSangre;
    }

    public Responsable getResponsable() {
        return responsable;
    }

    public void setResponsable(Responsable responsable) {
        this.responsable = responsable;
    }

    public ArrayList<Turno> getTurnos() {
        return turnos;
    }

    public void setTurnos(ArrayList<Turno> turnos) {
        this.turnos = turnos;
    }
    
}
