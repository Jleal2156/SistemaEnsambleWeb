<%@ page import="modelo.Operario"%>
<%Operario o = (Operario) request.getAttribute("operario");%>

<h2>Editar Operario</h2>

<form action="ActualizarServlet" method="post">

<input type="hidden" name="id" value="<%=o.getId()%>">

Nombre:
<input name="nombre" value="<%=o.getNombre()%>"><br>

Turno:
<input name="turno" value="<%=o.getTurno()%>"><br>

<button>Actualizar</button>

</form>