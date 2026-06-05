import net.salesianoslacuesta.pedido.Pedido;
import net.salesianoslacuesta.participante.Participante;
import net.salesianoslacuesta.pelicula.Pelicula;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Stack;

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
            } else if (opcion == 3){
                peliculas();
            }

        } while (opcion != 0);

        scanner.close();
    }  

    static void pedidos() {
        Queue<Pedido> cola = new LinkedList<>();
        Stack<Pedido> preparados = new Stack<>();

        cola.add(new Pedido("P001", "Carla", "Cafe con leche", true));
        cola.add(new Pedido("P002", "Mario", "Bocadillo de Lomo", false));
        cola.add(new Pedido("P003", "Marta", "Zumo natural", true));
        cola.add(new Pedido("P004", "Marcos", "Cortado leche y leche", false));
        cola.add(new Pedido("P005", "Aynara", "Infución", true));

        System.out.println("Pedidos pendientes: ");
        for (Pedido p : cola) {
            System.out.println(p);
        }

        System.out.println("Primer pedido: " + cola.peek());

        for (int i = 0; i < 3; i++) {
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

        intentos++; participantes.add(new Participante("W001", "Adrián", "Junior"));
        intentos++; participantes.add(new Participante("W002", "Paula", "Junior"));
        intentos++; participantes.add(new Participante("W003", "Daniel", "Senior"));
        intentos++; participantes.add(new Participante("W001", "Adrián", "Senior"));
        intentos++; participantes.add(new Participante("W004", "María", "Senior"));
        intentos++; participantes.add(new Participante("W005", "Diego", "Junior"));
        intentos++; participantes.add(new Participante("W006", "Nauzet", "Experto"));

        System.out.println("Participantes: ");
        for (Participante participante : participantes) {
            System.out.println(participante);
        }

        System.out.println("Intentos: " + intentos);
        System.out.println("Reales: " + participantes.size());

        HashMap<String, Integer> mapa = new HashMap<>();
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

    static void peliculas() {

        try {
            List<String> lineas = Files.readAllLines(Path.of("peliculas.csv"));
            lineas.remove(0);

            ArrayList<Pelicula> lista = new ArrayList<>();

            for (int i = 0; i < lineas.size(); i++) {
                String linea = lineas.get(i);
                String[] partes = linea.split(",");

                String titulo = partes[0];
                String genero = partes[1];
                int duracion = Integer.parseInt(partes[2]);

                lista.add(new Pelicula(titulo, genero, duracion));
            }

            int total = lista.size();
            int suma = 0;
            Pelicula mayor = lista.get(0);

            
            //Pelicula más larga
            for (int i = 0; i < lista.size(); i++) {
            Pelicula pelicula = lista.get(i);
            suma += pelicula.getDuracionMinutos();

            if (pelicula.getDuracionMinutos() > mayor.getDuracionMinutos()) {
                mayor = pelicula;
                }
            }

            double media = (double) suma / total;

            String resumen = "";
            resumen += "Total de películas: " + total;
            resumen += "Duración total: " + suma;
            resumen += "Duración media: " + media;
            resumen += "Película más larga: " + mayor.getTitulo();

            Files.writeString(Path.of("resumen_peliculas.txt"), resumen);

            String log = "Ejecución correcta: " + java.time.LocalDateTime.now();
            Files.writeString(Path.of("log_peliculas.txt"), log, StandardOpenOption.APPEND);

            System.out.println("Películas procesadas correctamente.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

} 
