<script>
function validar() {
    let nombre = document.forms["form"]["nombre"].value;
    let turno = document.forms["form"]["turno"].value;

    if (nombre === "" || turno === "") {
        alert("Todos los campos son obligatorios");
        return false;
    }

    if (nombre.length < 3) {
        alert("Nombre muy corto");
        return false;
    }

    return true;
}
</script>

<form name="form" action="OperarioServlet" method="post" onsubmit="return validar()">
Nombre: <input name="nombre"><br>
Turno: <input name="turno"><br>
<button>Guardar</button>
</form>