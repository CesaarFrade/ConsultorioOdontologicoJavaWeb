<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@include file = "components/header.jsp" %>
<%@include file = "components/bodyPrimeraParte.jsp" %>


        <h1>Alta Usuarios </h1>
        <p>Esto es un aparatado para dar de alta a los usuarios del sistema</p>
        <form class="user" action = "SvUsuarios" method = "POST">
                                <div class="form-group col">
                                    <div class="col-sm-6">
                                        <input type="text" class="form-control form-control-user" id="nombreUsu" name = "nombreUsu"
                                            placeholder="Nombre Usuario">
                                    </div>
                                    <br>
                                    <div class="col-sm-6">
                                        <input type="password" class="form-control form-control-user" id="contrasena" name = "contrasena"
                                            placeholder="Contraseña">
                                    </div>
                                    <br>
                                    <div class="col-sm-6">
                                        <input type="text" class="form-control form-control-user" id="rol" name = "rol"
                                            placeholder="Rol">
                                    </div>
                                    <br>
                                </div>
                                <button class="btn btn-primary btn-user btn-block" type = "submit">
                                    Crear Usuario
                                </button>
                                <hr>
                            </form>

<%@include file = "components/bodyFinal.jsp" %>
