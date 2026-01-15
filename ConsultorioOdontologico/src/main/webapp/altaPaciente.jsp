<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@include file = "components/header.jsp" %>
<%@include file = "components/bodyPrimeraParte.jsp" %>


        <h1>Alta Pacientes </h1>
        <p>Esto es un aparatado para dar de alta a los pacientes del sistema</p>
        <form class="user" action = "SvPacientes" method = "POST">
                                <div class="form-group col">
                                    <div class="col-sm-6">
                                        <input type="text" class="form-control form-control-user" id="nombre" name = "nombre"
                                            placeholder="Nombre">
                                    </div>
                                    <br>
                                    <div class="col-sm-6">
                                        <input type="text" class="form-control form-control-user" id="apellidos" name = "apellidos"
                                            placeholder="Apellidos">
                                    </div>
                                    <br>
                                    <div class="col-sm-6">
                                        <input type="text" class="form-control form-control-user" id="sexo" name = "sexo"
                                            placeholder="Sexo">
                                    </div>
                                    <br>
                                    <br>
                                    <div class="col-sm-6">
                                        <input type="text" class="form-control form-control-user" id="telefono" name = "telefono"
                                            placeholder="Teléfono">
                                    </div>
                                    <br>
                                    <br>
                                    <div class="col-sm-6">
                                        <input type="text" class="form-control form-control-user" id="direccion" name = "direccion"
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
                                        <input type="text" class="form-control form-control-user" id="obraSocial" name = "obraSocial"
                                            placeholder="Obra Social">
                                    </div>
                                    <br>
                                    <br>
                                    <div class="col-sm-6">
                                        <input type="text" class="form-control form-control-user" id="tipoSangre" name = "tipoSangre"
                                            placeholder="Tipo Sangre">
                                    </div>
                                    <br>
                                    <br>
                                </div>
                                <button class="btn btn-primary btn-user btn-block" type = "submit">
                                    Crear Paciente
                                </button>
                                <hr>
                            </form>

<%@include file = "components/bodyFinal.jsp" %>
