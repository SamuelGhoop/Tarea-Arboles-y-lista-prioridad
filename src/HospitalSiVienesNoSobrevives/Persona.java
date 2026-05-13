package HospitalSiVienesNoSobrevives;

import java.util.PriorityQueue;

public class Persona implements Comparable<Persona> {
    private String nombre;
    private String apellido;
    private int prioridad;
    private TypePersona typePersona;

    public Persona(String nombre, String apellido, int prioridad, TypePersona typePersona) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.prioridad = prioridad;
        this.typePersona = typePersona;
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

    public int getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    public TypePersona getTypePersona() {
        return typePersona;
    }

    public void setTypePersona(TypePersona typePersona) {
        this.typePersona = typePersona;
    }

    @Override
    public int compareTo(Persona o) {
        int p1 = 0, p2 = 0;
        if (this.prioridad == o.prioridad) {
            if (this.typePersona == TypePersona.MEDICO) p1 = 1;
            else if (this.typePersona == TypePersona.CLIENTE) p1 = 2;
            else if (this.typePersona == TypePersona.DIRECTIVO) p1 = 3;


            if (o.typePersona == TypePersona.MEDICO) p2 = 1;
            else if (o.typePersona == TypePersona.CLIENTE) p2 = 2;
            else if (o.typePersona == TypePersona.DIRECTIVO) p2 = 3;
if (p1 == p2){
            if (Math.random() < 0.5) {
                return -1;
            } else {
                return 1;
            }
        } return p1-p2;
        }
        return o.prioridad-this.prioridad;

    }

    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", prioridad=" + prioridad +
                ", typePersona=" + typePersona +
                '}';
    }

    public static void main(String[] args) {
        PriorityQueue<Persona> cola = new PriorityQueue<>();

        Persona p1 = new Persona("Juan", "Perez", 5, TypePersona.DIRECTIVO);
        Persona p2 = new Persona("Ana", "Gomez", 5, TypePersona.MEDICO);
        Persona p3 = new Persona("Carlos", "Lopez", 8, TypePersona.CLIENTE);
        Persona p4 = new Persona("Maria", "Torres", 5, TypePersona.MEDICO);

        cola.add(p1);
        cola.add(p2);
        cola.add(p3);
        cola.add(p4);

        while (!cola.isEmpty()) {
            System.out.println(cola.poll());
        }
}}
