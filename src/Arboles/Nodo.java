package Arboles;

public class Nodo<S>{
    S data;
    Nodo<S> izquierdo;
    Nodo<S> derecho;

    public Nodo(S data){
        this.data =data;
        izquierdo=null;
        derecho=null;
    }
}
