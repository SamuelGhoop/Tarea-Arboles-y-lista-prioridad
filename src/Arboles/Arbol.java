package Arboles;

public class Arbol<M extends Comparable<M>> {
    private Nodo<M> raiz;

    public Arbol() {
        this.raiz = null;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    public void insertar(M dato) {
        raiz = insertarRec(raiz, dato);
    }

    private Nodo<M> insertarRec(Nodo<M> nodo, M dato) {
        if (nodo == null) {
            return new Nodo<>(dato);
        }
        if (dato.compareTo(nodo.data) < 0) {
            nodo.izquierdo = insertarRec(nodo.izquierdo, dato);
        } else if (dato.compareTo(nodo.data) > 0) {
            nodo.derecho = insertarRec(nodo.derecho, dato);
        }
        return nodo;
    }

    public void preorden() {
        preordenRec(raiz);
        System.out.println();
    }

    private void preordenRec(Nodo<M> nodo) {
        if (nodo == null) return;
        System.out.print(nodo.data + " ");
        preordenRec(nodo.izquierdo);
        preordenRec(nodo.derecho);
    }

    public void inorden() {
        inordenRec(raiz);
        System.out.println();
    }

    private void inordenRec(Nodo<M> nodo) {
        if (nodo == null) return;
        inordenRec(nodo.izquierdo);
        System.out.print(nodo.data + " ");
        inordenRec(nodo.derecho);
    }

    public void postorden() {
        postordenRec(raiz);
        System.out.println();
    }

    private void postordenRec(Nodo<M> nodo) {
        if (nodo == null) return;
        postordenRec(nodo.izquierdo);
        postordenRec(nodo.derecho);
        System.out.print(nodo.data + " ");
    }

    public boolean buscar(M dato) {
        return buscarRec(raiz, dato);
    }

    private boolean buscarRec(Nodo<M> nodo, M dato) {
        if (nodo == null) return false;
        if (dato.compareTo(nodo.data) == 0) return true;
        if (dato.compareTo(nodo.data) < 0) {
            return buscarRec(nodo.izquierdo, dato);
        }
        return buscarRec(nodo.derecho, dato);
    }

    public void eliminar(M dato) {
        raiz = eliminarRec(raiz, dato);
    }

    private Nodo<M> eliminarRec(Nodo<M> nodo, M dato) {
        if (nodo == null) return null;

        if (dato.compareTo(nodo.data) < 0) {
            nodo.izquierdo = eliminarRec(nodo.izquierdo, dato);
        } else if (dato.compareTo(nodo.data) > 0) {
            nodo.derecho = eliminarRec(nodo.derecho, dato);
        } else {
            if (nodo.izquierdo == null) return nodo.derecho;
            if (nodo.derecho == null) return nodo.izquierdo;

            Nodo<M> menor = minimo(nodo.derecho);
            nodo.data = menor.data;
            nodo.derecho = eliminarRec(nodo.derecho, menor.data);
        }
        return nodo;
    }

    private Nodo<M> minimo(Nodo<M> nodo) {
        while (nodo.izquierdo != null) {
            nodo = nodo.izquierdo;
        }
        return nodo;
    }

    public void eliminarPorPosicion(int posicion) {
        M dato = obtenerPorPosicion(posicion);
        if (dato != null) {
            eliminar(dato);
        }
    }

    public M obtenerPorPosicion(int posicion) {
        int[] contador = {0};
        return obtenerPorPosicionRec(raiz, posicion, contador);
    }

    private M obtenerPorPosicionRec(Nodo<M> nodo, int posicion, int[] contador) {
        if (nodo == null) return null;

        M izq = obtenerPorPosicionRec(nodo.izquierdo, posicion, contador);
        if (izq != null) return izq;

        if (contador[0] == posicion) return nodo.data;
        contador[0]++;

        return obtenerPorPosicionRec(nodo.derecho, posicion, contador);
    }

    public static void main(String[] args) {
        Arbol<Integer> arbol = new Arbol<>();

        System.out.println("Vacio: " + arbol.estaVacio());

        arbol.insertar(50);
        arbol.insertar(30);
        arbol.insertar(70);
        arbol.insertar(20);
        arbol.insertar(40);
        arbol.insertar(60);
        arbol.insertar(80);

        System.out.println("Vacio: " + arbol.estaVacio());

        System.out.print("Preorden:  ");
        arbol.preorden();
        System.out.print("Inorden:   ");
        arbol.inorden();
        System.out.print("Postorden: ");
        arbol.postorden();

        System.out.println("Buscar 40: " + arbol.buscar(40));
        System.out.println("Buscar 99: " + arbol.buscar(99));

        System.out.println("Posicion 0 (inorden): " + arbol.obtenerPorPosicion(0));
        System.out.println("Posicion 3 (inorden): " + arbol.obtenerPorPosicion(3));

        System.out.println("Eliminar 30 (nodo con 2 hijos)...");
        arbol.eliminar(30);
        System.out.print("Inorden: ");
        arbol.inorden();

        System.out.println("Eliminar por posicion 0...");
        arbol.eliminarPorPosicion(0);
        System.out.print("Inorden: ");
        arbol.inorden();
    }
}