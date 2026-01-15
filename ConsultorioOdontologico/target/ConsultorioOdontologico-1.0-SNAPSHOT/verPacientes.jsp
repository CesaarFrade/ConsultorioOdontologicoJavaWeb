<%@page import="com.mycompany.consultorioodontologico.logica.Paciente"%>
<%@page import="java.util.List"%>
<%@page import="com.mycompany.consultorioodontologico.logica.Odontologo"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@include file = "components/header.jsp" %>
<%@include file = "components/bodyPrimeraParte.jsp" %>
<%@page import="java.text.SimpleDateFormat"%>
<%
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
%>

<!-- Page Heading -->
                    <h1 class="h3 mb-2 text-gray-800">Pacientes del Sistema</h1>
                    <p class="mb-4">A continuación podrá visualizar la lista completa de pacientes</p>

                    <!-- DataTales Example -->
                    <div class="card shadow mb-4">
                        <div class="card-header py-3">
                            <h6 class="m-0 font-weight-bold text-primary">DataTables Example</h6>
                        </div>
                        <div class="card-body">
                            <div class="table-responsive">
                                <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                                    <thead>
                                        <tr>
                                            <th>Id</th>
                                            <th>Nombre</th>
                                            <th>Apellidos</th>
                                            <th>Sexo</th>
                                            <th>Teléfono</th>
                                            <th>Dirección</th>
                                            <th>Tipo Sangre</th>
                                            <th>Obra Social</th>
                                            <th>Fecha Nacimiento</th>
                                            <th style =" width: 210px">Accion</th>
                                        </tr>
                                    </thead>
                                    <tfoot>
                                        <tr>
                                            <th>Id</th>
                                            <th>Nombre</th>
                                            <th>Apellidos</th>
                                            <th>Sexo</th>
                                            <th>Teléfono</th>
                                            <th>Dirección</th>
                                            <th>Tipo Sangre</th>
                                            <th>Obra Social</th>
                                            <th>Fecha Nacimiento</th>
                                            <th style =" width: 210px">Accion</th>
                                        </tr>
                                    </tfoot>
                                    <%List<Paciente> listaPacientes = (List) request.getSession().getAttribute("listaPacientes");%>
                                    <tbody>
                                        <%for(Paciente paciente : listaPacientes){%>                                       
                                        <tr>
                                            <td><%=paciente.getIdPersona() %></td>
                                            <td><%=paciente.getNombre() %></td>
                                            <td><%=paciente.getApellidos() %></td>
                                            <td><%=paciente.getSexo() %></td>
                                            <td><%=paciente.getTelefono() %></td>
                                            <td><%=paciente.getDireccion() %></td>
                                            <td><%=paciente.getTipoSangre() %></td>
                                            <td><%=paciente.getObraSocial() %></td>
                                            <td><%=sdf.format(paciente.getFechaNac()) %></td>
                                            <td style="display: flex; width: 230px;">
                                            <form name="eliminar" action="SvElimPacientes" method="POST"> <!-- esto es para mandar el codigo al servlet -->
                                              <button type="submit" class="btn btn-primary btn-user btn-block" style="background-color:red; margin-right: 5px;">
                                                <i class="fas fa-trash-alt"></i> Eliminar
                                              </button>
                                              <input type="hidden" name="id" value="<%=paciente.getIdPersona()%>"/> <!-- esto es para mandar el codigo al servlet -->
                                            </form>

                                            <form name="editar" action="SvEditPacientes" method="GET"> <!-- esto es para mandar el codigo al servlet -->
                                              <button type="submit" class="btn btn-primary btn-user btn-block" style="margin-left: 5px;">
                                                <i class="fas fa-pencil-alt"></i> Editar
                                              </button>
                                              <input type="hidden" name="id" value="<%=paciente.getIdPersona()%>"/> <!-- esto es para mandar el codigo al servlet -->
                                            </form>
                                          </td>
                                        </tr>
                                        <% } %>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>

                </div>
                <!-- /.container-fluid -->

            </div>
            <!-- End of Main Content -->
            <!-- Page level plugins -->
            <script src="vendor/datatables/jquery.dataTables.min.js"></script>
            <script src="vendor/datatables/dataTables.bootstrap4.min.js"></script>
            <!-- Page level custom scripts -->
            <script src="js/demo/datatables-demo.js"></script>
<%@include file = "components/bodyFinal.jsp" %>
