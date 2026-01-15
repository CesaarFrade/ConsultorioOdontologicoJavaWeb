package com.mycompany.consultorioodontologico.logica;

import com.mycompany.consultorioodontologico.persistencia.ControladoraPersistencia;
import com.mycompany.consultorioodontologico.persistencia.exceptions.NonexistentEntityException;
import java.util.Date;
import java.util.List;

/**
 *
 * @author César
 */
public class Controladora {
    ControladoraPersistencia controlPersis = new ControladoraPersistencia();
    
    public void crearUsuario(String nombreUsuario, String contrasena, String rol){
        Usuario usuario = new Usuario();
        usuario.setNombreUsuario(nombreUsuario);
        usuario.setContrasena(contrasena);
        usuario.setRol(rol);
        controlPersis.crearUsusario(usuario);
    }

    public List<Usuario> getUsuarios() {
        return controlPersis.getUsuarios();
    }

    public void borrarUsuario(int id) throws NonexistentEntityException {
        controlPersis.borrarUsuario(id);
    }

    public Usuario traerUsuario(int id) {
        return controlPersis.traerUsuario(id);
    }

    public void editarUsuario(Usuario usu) throws Exception {
        controlPersis.editarUsuario(usu);
    }
    
    public void crearOdontologo(String sexo, String nombre, String apellido, String telefono, String direccion, Date fechaNac, String especialidad){
        Odontologo odontologo = new Odontologo();
        odontologo.setSexo(sexo);
        odontologo.setApellidos(apellido);
        odontologo.setNombre(nombre);
        odontologo.setDireccion(direccion);
        odontologo.setFechaNac(fechaNac);
        odontologo.setEspecialidad(especialidad);
        odontologo.setTelefono(telefono);
        controlPersis.crearOdontologo(odontologo);
    }

    public List<Odontologo> getOdontologos() {
        return controlPersis.getOdontologos();
    }

    public void borrarOdontologo(int id) throws NonexistentEntityException {
        controlPersis.borrarOdontologo(id);
    }

    public Odontologo traerOdontologo(int id) {
        return controlPersis.traerOdontologo(id);
    }

    public void editarOdontologo(Odontologo odontologo) throws Exception {
        controlPersis.editarOdontologo(odontologo);
    }

    public void crearPaciente(String sexo, String nombre, String apellidos, String telefono, String direccion, Date fechaNac, String apellidos0, String tipoSangre, String obraSocial) {
        Paciente paciente = new Paciente();
        paciente.setSexo(sexo);
        paciente.setApellidos(apellidos);
        paciente.setNombre(nombre);
        paciente.setDireccion(direccion);
        paciente.setFechaNac(fechaNac);
        paciente.setTipoSangre(tipoSangre);
        paciente.setTelefono(telefono);
        paciente.setObraSocial(obraSocial);
        controlPersis.crearPaciente(paciente);
    }

    public List<Paciente> getPacientes() {
        return controlPersis.getPacientes();
    }

    public void borrarPaciente(int id) throws NonexistentEntityException {
        controlPersis.borrarPaciente(id);
    }

    public Paciente traerPaciente(int id) {
        return controlPersis.traerPaciente(id);
    }

    public void editarPaciente(Paciente paciente) throws Exception {
        controlPersis.editarPaciente(paciente);
    }

    public boolean iniciarSesion(String usuario, String contrasena) {
        List<Usuario> listaUsuarios = getUsuarios();
        boolean datosCorrectos = false;
        for(Usuario usuario0 : listaUsuarios){
            if(usuario0.getNombreUsuario().equals(usuario)){
                if(usuario0.getContrasena().equals(contrasena)){
                    datosCorrectos = true;
                    continue;
                }
            }
        }
        return datosCorrectos;
    }
}
