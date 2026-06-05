
import net.salesianoslacuesta.pedido.Pedido;
import net.salesianoslacuesta.participante.Participante;
import net.salesianoslacuesta.pelicula.Pelicula;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.ioException;



public class App {
    public static void main(String[] args) throws Exception {
       Scanner scanner = new Scanner(System.in);
       int opcion;

       do {
        System.out.println("Menú principal:");
          System.out.println("1. Pedidos ");
          System.out.println("2. Participantes");
          System.out.println("3. Peliculas");
          System.out.println("0. Salir");
          System.out.println("Elige una opción: ");
          opcion = scanner.nextInt();

          if (opcion == 1) {
            pedidos();
          } else if (opcion == 2) {
             participantes();
          } else {
             peliculas();
          }

    } while (opcion != 0);

    static void pedidos() { // Creé un método pedidos para lo de las opciones
            Queue<Pedido> cola = new LinkedList<>();
            Stack<Pedido> preparados = new Stack<>();

        cola.add(new Pedido("P001", "Carla", "Cafe con leche", true));
        cola.add(new Pedido("P002", "Mario", "Bocadillo de Lomo", false));
        cola.add(new Pedido("P003", "Marta", "Zumo natural", true));
        cole.add(new Pedido("P004", "Marcos", "Cortado leche y leche", false));
        cola.add(new Pedido("P005", "Aynara", "Infución", true));

        System.out.println("Pedidos pendientes: ");
        for (int i = 0; i < cola.size(); i++) {
             System.out.println(cola.peek());
        }
        System.out.println("Primer pedido: " + cola.peek());

        for (int i = 0; i < 3 ; i++) {
            preparados.push(cola.poll());
        }
        System.out.println("Último preparado: " + preparados.peek());
        System.out.println("Extrayendo: " + preparados.pop());
        System.out.println("Pendientes restantes: " + cola.size());
        System.out.println("¿Cola vacía? " + cola.isEmpty());

    }

    
    //TENGO Q HACER EL COMMIT DE TODO

    }
}
