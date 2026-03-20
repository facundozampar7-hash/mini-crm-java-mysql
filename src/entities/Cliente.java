package entities;

public class Cliente {

    private int id;
    private String nombre;
    private String telefono;
    private double monto;

    public Cliente() {}

    public Cliente(String nombre, String telefono, double monto) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.monto = monto;
    }

    public Cliente(int id, String nombre, String telefono, double monto) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.monto = monto;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }

    @Override
public String toString() {
    return "Cliente{" +
            "id=" + id +
            ", nombre='" + nombre + '\'' +
            ", telefono='" + telefono + '\'' +
            ", monto=" + monto +
            '}';
}
}

