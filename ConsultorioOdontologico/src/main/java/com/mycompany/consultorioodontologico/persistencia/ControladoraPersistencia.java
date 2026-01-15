package com.mycompany.consultorioodontologico.persistencia;

import com.mycompany.consultorioodontologico.logica.Odontologo;
import com.mycompany.consultorioodontologico.logica.Paciente;
import com.mycompany.consultorioodontologico.logica.Usuario;
import com.mycompany.consultorioodontologico.persistencia.exceptions.NonexistentEntityException;
import java.util.List;
/**
 *
 * @author César
 */
public class ControladoraPersistencia {
    HorarioJpaController horarioJpa = new HorarioJpaController();
    OdontologoJpaController odontologoJpa = new OdontologoJpaController();
    SecretarioJpaController secretarioJpa = new SecretarioJpaController();
    PacienteJpaController pacienteJpa = new PacienteJpaController();
    ResponsableJpaController responsableJpa = new ResponsableJpaController();
    PersonaJpaController personaJpa = new PersonaJpaController();
    UsuarioJpaController usuarioJpa = new UsuarioJpaController();
    TurnoJpaController turno = new TurnoJpaController();

    public ControladoraPersistencia() {
    }

    public void crearUsusario(Usuario usuario) {
        usuarioJpa.create(usuario);
    }

    public List<Usuario> getUsuarios() {
        return usuarioJpa.findUsuarioEntities();
    }

    public void borrarUsuario(int id) throws NonexistentEntityException {
        usuarioJpa.destroy(id);
    }

    public Usuario traerUsuario(int id) {
        return usuarioJpa.findUsuario(id);
    }

    public void editarUsuario(Usuario usu) throws Exception {
        usuarioJpa.edit(usu);
    }

    public void crearOdontologo(Odontologo odontologo) {
        odontologoJpa.create(odontologo);
    }

    public List<Odontologo> getOdontologos() {
        return odontologoJpa.findOdontologoEntities();
    }

    public void borrarOdontologo(int id) throws NonexistentEntityException {
        odontologoJpa.destroy(id);
    }

    public Odontologo traerOdontologo(int id) {
        return odontologoJpa.findOdontologo(id);
    }

    public void editarOdontologo(Odontologo odontologo) throws Exception {
        odontologoJpa.edit(odontologo);
    }

    public void crearPaciente(Paciente paciente) {
        pacienteJpa.create(paciente);
    }

    public List<Paciente> getPacientes() {
        return pacienteJpa.findPacienteEntities();
    }

    public void borrarPaciente(int id) throws NonexistentEntityException {
        pacienteJpa.destroy(id);
    }

    public Paciente traerPaciente(int id) {
        return pacienteJpa.findPaciente(id);
    }

    public void editarPaciente(Paciente paciente) throws Exception {
        pacienteJpa.edit(paciente);
    }
}
