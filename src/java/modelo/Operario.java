package modelo;

public class Operario {
    private final int id;
    private final String nombre;
    private final String turno;

    public Operario(int id, String nombre, String turno) {
        this.id = id;
        this.nombre = nombre;
        this.turno = turno;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTurno() { return turno; }
}
