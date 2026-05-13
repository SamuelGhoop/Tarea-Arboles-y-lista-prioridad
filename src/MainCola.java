import java.util.PriorityQueue;

public class MainCola {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(10);
        pq.add(5);
        pq.add(-60);

        while (!pq.isEmpty()){
            System.out.println(pq.poll());
        }


        PriorityQueue<Paciente> p = new PriorityQueue<>();
        Paciente p1 = new Paciente("Tung tung tung","Sahur",18,100);
        Paciente p2 = new Paciente("Karr karr kir kurr","Kirr",3,32);
        Paciente p3 = new Paciente("Brr brr","Patapim",30,100);

        p.add(p1);
        p.add(p2);
        p.add(p3);

        while (!p.isEmpty()){
            System.out.println(p.poll());
        }

        System.out.println("");
        PriorityQueue<Cliente> priorityQueuecliente = new PriorityQueue<>();
        Cliente c1 = new Cliente("Mario","Castañeda",Typeclient.VIP);
        Cliente c2 = new Cliente("Rene","Garcia",Typeclient.DOMICILIOVIP);
        Cliente c3 = new Cliente("El coste","Buelvas",Typeclient.NORMAL);
        Cliente c4 = new Cliente("Charles","Darwin",Typeclient.DOMICILIO);




        priorityQueuecliente.add(c1);
        priorityQueuecliente.add(c2);
        priorityQueuecliente.add(c3);
        priorityQueuecliente.add(c4);

        while (!priorityQueuecliente.isEmpty()){
            System.out.println(priorityQueuecliente.poll());
        }

    }
}
