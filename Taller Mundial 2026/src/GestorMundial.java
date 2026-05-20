import java.util.*;

public class GestorMundial {

    private ArrayList<Jugador> jugadores;
    private ArrayList<Tecnico> tecnicos;
    private Scanner sc;
    private int contadorId;

    public GestorMundial() {
        jugadores = new ArrayList<>();
        tecnicos = new ArrayList<>();
        sc = new Scanner(System.in);
        contadorId = 1;
    }

    private int leerEntero(String campo, int min, int max) {
        while (true) {
            System.out.print(campo + " (" + min + "-" + max + "): ");
            String texto = sc.nextLine().trim();
            try {
                int valor = Integer.parseInt(texto);
                if (valor < min || valor > max) {
                    System.out.println("Debe estar entre " + min + " y " + max);
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("'" + texto + "' no es un número entero válido.");
            }
        }
    }

    private double leerDouble(String campo, double min, double max) {
        while (true) {
            System.out.print(campo + ": ");
            String texto = sc.nextLine().trim();
            try {
                double valor = Double.parseDouble(texto);
                if (valor < min || valor > max) {
                    System.out.println("Fuera de rango");
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("No es un número decimal válido.");
            }
        }
    }

    public void agregarJugador() {
        System.out.println("\nREGISTRAR NUEVO JUGADOR");
        try {
            System.out.print("Nombre: ");
            String nombre = sc.nextLine().trim();

            int edad = leerEntero("Edad", 15, 50);

            System.out.print("Nacionalidad: ");
            String nac = sc.nextLine().trim();

            System.out.print("Posición (Delantero/Mediocampista/Defensa/Portero): ");
            String pos = sc.nextLine().trim();

            int dorsal = leerEntero("Dorsal", 1, 99);

            System.out.print("Equipo: ");
            String equipo = sc.nextLine().trim();

            Jugador j = new Jugador(contadorId++, nombre, edad, nac, pos, dorsal, equipo);
            jugadores.add(j);

            System.out.println("Jugador registrado. Total: " + jugadores.size());

        } catch (IllegalArgumentException e) {
            System.out.println("Error de validación: " + e.getMessage());
        }
    }

    public void listarJugadores() {
        System.out.println("\nLISTA DE JUGADORES (" + jugadores.size() + " registrados)");
        if (jugadores.isEmpty()) {
            System.out.println("No hay jugadores registrados aún.");
            return;
        }
        for (Jugador j : jugadores) {
            System.out.println(j.describir());
            System.out.println("─────────────────────");
        }
    }

    public Jugador buscarJugadorPorId(int id) throws JugadorNoEncontradoException {
        for (Jugador j : jugadores) {
            if (j.getId() == id) return j;
        }
        throw new JugadorNoEncontradoException(id);
    }

    public void actualizarGoles() {
        System.out.print("\nID del jugador a actualizar: ");
        try {
            int id = leerEntero("ID", 1, Integer.MAX_VALUE);
            Jugador j = buscarJugadorPorId(id);

            int goles = leerEntero("Goles", 0, 999);

            j.setGoles(goles);
            System.out.println("Actualizado: " + j.exportarDatos());

        } catch (JugadorNoEncontradoException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public void eliminarJugador() {
        System.out.print("\nID del jugador a eliminar: ");
        try {
            int id = leerEntero("ID", 1, Integer.MAX_VALUE);
            Jugador j = buscarJugadorPorId(id);

            jugadores.remove(j);
            System.out.println("Jugador '" + j.getNombre() + "' eliminado.");
            System.out.println("Quedan: " + jugadores.size() + " jugadores.");

        } catch (JugadorNoEncontradoException e) {
            System.out.println(e.getMessage());
        }
    }

    public void mostrarEstadisticas() {
        System.out.println("\nESTADÍSTICAS DEL MUNDIAL 2026");
        System.out.println("Total jugadores: " + jugadores.size());

        int totalGoles = 0;
        Jugador topGoleador = null;

        for (Jugador j : jugadores) {
            totalGoles += j.getGoles();
            if (topGoleador == null || j.getGoles() > topGoleador.getGoles())
                topGoleador = j;
        }

        System.out.println("Total goles: " + totalGoles);
        if (topGoleador != null)
            System.out.println("Goleador: " + topGoleador.getNombre() + " con " + topGoleador.getGoles() + " goles");
    }
    public void buscarYMostrar() {
        System.out.print("\nID del jugador a buscar: ");
        try {
            int id = leerEntero("ID", 1, Integer.MAX_VALUE);
            Jugador j = buscarJugadorPorId(id);
            System.out.println("\n" + j.describir());
        } catch (JugadorNoEncontradoException e) {
            System.out.println(e.getMessage());
        }
    }

    public void exportarTodos() {
        System.out.println("\nEXPORTAR JUGADORES (Formato CSV)");
        if (jugadores.isEmpty()) {
            System.out.println("No hay jugadores para exportar.");
            return;
        }
        for (Jugador j : jugadores) {
            System.out.println(j.exportarCSV());
        }
    }
}