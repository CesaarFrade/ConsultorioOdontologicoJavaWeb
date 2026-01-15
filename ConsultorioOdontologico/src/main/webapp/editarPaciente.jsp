<%@page import="com.mycompany.consultorioodontologico.logica.Paciente"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@include file = "components/header.jsp" %>
<%@include file = "components/bodyPrimeraParte.jsp" %>


        <h1>Editar Pacientes </h1>
        <p>Esto es un aparatado para editar a los pacientes del sistema</p>
        <%Paciente paciente = (Paciente) request.getSession().getAttribute("pacienteEditar");%>
        <form class="user" action = "SvEditPacientes" method = "POST">
                                <div class="form-group col">
                                    <div class="col-sm-6">
                                        <input type="text" class="form-control form-control-user" id="nombre" name = "nombre" value ="<%=paciente.getNombre()%>"
                                            placeholder="Nombre">
                                    </div>
                                    <br>
                                    <div class="col-sm-6">
                                        <input type="text" class="form-control form-control-user" id="apellidos" name = "apellidos" value ="<%=paciente.getApellidos()%>"
                                            placeholder="Apellidos">
                                    </div>
                                    <br>
                                    <div class="col-sm-6">
                                        <input type="text" class="form-control form-control-user" id="sexo" name = "sexo" value ="<%=paciente.getSexo()%>"
                                            placeholder="Sexo">
                                    </div>
                                    <br>
                                    <br>
                                    <div class="col-sm-6">
                                        <input type="text" class="form-control form-control-user" id="telefono" name = "telefono" value ="<%=paciente.getTelefono()%>"
                                            placeholder="Teléfono">
                                    </div>
                                    <br>
                                    <br>
                                    <div class="col-sm-6">
                                        <input type="text" class="form-control form-control-user" id="direccion" name = "direccion" value ="<%=paciente.getDireccion()%>"
                                            placeholder="Dirección">
                                    </div>
                                    <br>
                                    <div class="col-sm-6">
                                        <input type="date" class="form-control form-control-user" id="fechaNac" name = "fechaNac" 
                                            placeholder="Fecha Nacimiento">
                                    </div>
                                    <br>
                                    <br>
                                    <div class="col-sm-6">
                                        <input type="text" class="form-control form-control-user" id="obraSocial" name = "obraSocial" value ="<%=paciente.getObraSocial()%>"
                                            placeholder="Obra Social">
                                    </div>
                                    <br>
                                    <br>
                                    <div class="col-sm-6">
                                        <input type="text" class="form-control form-control-user" id="tipoSangre" name = "tipoSangre" value ="<%=paciente.getTipoSangre()%>"
                                            placeholder="Tipo Sangre">
                                    </div>
                                    <br>
                                    <br>
                                </div>
                                <button class="btn btn-primary btn-user btn-block" type = "submit">
                                    Editar Paciente
                                </button>
                                <hr>
                            </form>

<%@include file = "components/bodyFinal.jsp" %>
