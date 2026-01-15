<%-- 
    Document   : altaUsuario
    Created on : 24 jul 2025, 17:46:38
    Author     : César
--%>

<%@page import="com.mycompany.consultorioodontologico.logica.Usuario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@include file = "components/header.jsp" %>
<%@include file = "components/bodyPrimeraParte.jsp" %>


        <h1>Editar Usuarios </h1>
        <p>Esto es un aparatado para dar editar a los usuarios del sistema</p>
        <%Usuario usu = (Usuario) request.getSession().getAttribute("usuarioEditar");%>
        <form class="user" action = "SvEditUsuarios" method = "POST">
                                <div class="form-group col">
                                    <div class="col-sm-6">
                                        <input type="text" class="form-control form-control-user" id="nombreUsu" name = "nombreUsu"
                                            placeholder="Nombre Usuario" value ="<%=usu.getNombreUsuario()%>">
                                    </div>
                                    <br>
                                    <div class="col-sm-6">
                                        <input type="password" class="form-control form-control-user" id="contrasena" name = "contrasena"
                                            placeholder="Contraseña" value ="<%=usu.getContrasena()%>">
                                    </div>
                                    <br>
                                    <div class="col-sm-6">
                                        <input type="text" class="form-control form-control-user" id="rol" name = "rol"
                                            placeholder="Rol" value ="<%=usu.getRol()%>">
                                    </div>
                                    <br>
                                </div>
                                <button class="btn btn-primary btn-user btn-block" type = "submit">
                                    Editar Usuario
                                </button>
                                <hr>
                                </a>
                            </form>

<%@include file = "components/bodyFinal.jsp" %>
