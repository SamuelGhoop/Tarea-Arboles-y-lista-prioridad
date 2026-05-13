public class Cliente implements Comparable<Cliente> {
    private String nombre;
    private String apellido;
    private Typeclient typeclient;

public Cliente(){}
    public Cliente(String nombre, String apellido, Typeclient typeclient) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.typeclient = typeclient;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Typeclient getTypeclient() {
        return typeclient;
    }

    public void setTypeclient(Typeclient typeclient) {
        this.typeclient = typeclient;
    }

    @Override
    public int compareTo(Cliente o) {
        int p1, p2;
        if (this.typeclient == Typeclient.VIP) p1 = 1;
        else if (this.typeclient == Typeclient.NORMAL) p1 = 2;
        else if (this.typeclient == Typeclient.DOMICILIOVIP) p1 = 2;
        else p1 = 3;

        if (o.typeclient == Typeclient.VIP) p2 = 1;
        else if (o.typeclient == Typeclient.NORMAL) p2 = 2;
        else if (o.typeclient == Typeclient.DOMICILIOVIP) p2 = 2;
        else p2 = 3;

        if (p1 == p2) {
            return this.nombre.compareTo(o.nombre);
        }
        return p1 - p2;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", typeclient=" + typeclient +
                '}';
    }
}
