<%@ page import="java.util.*, modelo.Operario"%>
<table border="1">
<tr><th>ID</th><th>Nombre</th><th>Turno</th></tr>
<%
List<Operario> lista=(List<Operario>)request.getAttribute("lista");
for(Operario o:lista){
%>
<tr>
<td><%=o.getId()%></td>
<td><%=o.getNombre()%></td>
<td><%=o.getTurno()%></td>
<td>
<a href="<%=request.getContextPath()%>/OperarioServlet?accion=editar&id=<%=o.getId()%>">Editar</a>
<a href="OperarioServlet?accion=eliminar&id=<%=o.getId()%>">Eliminar</a>
</td>
</tr>
<%}%>
</table>
