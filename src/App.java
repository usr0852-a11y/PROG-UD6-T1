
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

    static void participantes() {
        HashSet<Participante> participantes = new HashSet<>();
        int intentos = 0;

        //Añadimos participantes por lo que los intentos van subiendo
        intentos++; participantes.add(new Participante("W001", "Adrián", "Junior"));
        intentos++; participantes.add(new Participante("W002", "Paula", "Junior"));
        intentos++; participantes.add(new Participante("W003", "Daniel", "Senior"));
        intentos++; participantes.add(new Participante("W001", "Adrián", "Senior"));
        intentos++; participantes.add(new Participante("W004", "María", "Senior"));
        intentos++; participantes.add(new Participante("W005", "Diego", "Junior"));
        intentos++; participantes.add(new Participante("W006", "Nauzet", "Experto"));

        // Muestra los participantes
        System.out.println("Participantes: ");
        for (Participante participante : participantes){
            System.out.println(participante);
        }
        System.out.println("Intentos: " + intentos); // el numero de intentos son 7
        System.out.println("Reales: " + participantes.size()); // pero al haber uno repetido los reales son 6
        // No se añaden los duplicados por el equals y el hashCode ya que están basándonse en jugador
        // Como dije antes si dos participantes tienen el mismo idJugador, el hashSet los considera iguales y rechaza el segundo

        HashMap<String, Integer> mapa = new HashMap<>(); // si la cateogria ya existe en elmapa suma 1, si no la crea con valor 1
        for (Participante participante : participantes) {
        if (mapa.containsKey(participante.getCategoria())) {
            mapa.put(participante.getCategoria(), mapa.get(participante.getCategoria()) + 1);
        } else {
            mapa.put(participante.getCategoria(), 1);
        }
}
        System.out.println("Mapa: " + mapa);
        System.out.println("Junior: " + mapa.get("Junior"));
        System.out.println("¿Existe Experto?" + mapa.containsKey("Experto"));

        if (mapa.containsKey("Experto")) {
            mapa.remove("Experto");
        }
        System.out.println("Categorias: " + mapa.keySet());
    }
    //TENGO Q HACER EL COMMIT DE AQUI

    }
}
