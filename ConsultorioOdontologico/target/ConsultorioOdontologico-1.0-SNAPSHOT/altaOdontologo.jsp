<%@page import="java.util.Date"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@include file = "components/header.jsp" %>
<%@include file = "components/bodyPrimeraParte.jsp" %>


        <h1>Aquí puedes dar de alta a nuevos odontólogos! </h1>
        <form class="user" action = "SvOdontologos" method = "POST">
                                <div class="form-group col">
                                    <div class="col-sm-6">
                                        <input type="text" class="form-control form-control-user" id="sexo" name = "sexo"
                                            placeholder="Sexo">
                                    </div>
                                    <br>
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
                                        <input type="text" class="form-control form-control-user" id="telefono" name = "telefono"
                                            placeholder="Teléfono">
                                    </div>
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
                                    <div class="col-sm-6">
                                        <input type="text" class="form-control form-control-user" id="especialidad" name = "especialidad"
                                            placeholder="Especialidad">
                                    </div>
                                    <br>
                                </div>
                                <button button class="btn btn-primary btn-user btn-block" type = "submit">
                                    Alta Odontólogo
                                </button>                            
                                <hr>
                            </form>
                            <script>
                                // Establece la fecha máxima como hoy
                                const fechaInput = document.getElementById('fechaNac');
                                const hoy = new Date().toISOString().split('T')[0];
                                fechaInput.max = hoy;
                            </script>

<%@include file = "components/bodyFinal.jsp" %>
