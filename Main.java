import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Bienvenido al juego de memoria!");

		// Crear jugadores
		System.out.print("Nombre del Jugador 1: ");
		String nombre1 = scanner.nextLine();
		System.out.print("Nombre del Jugador 2: ");
		String nombre2 = scanner.nextLine();
		Jugador jugador1 = new Jugador(nombre1);
		Jugador jugador2 = new Jugador(nombre2);
		ArrayList<Jugador> jugadores = new ArrayList<>();
		jugadores.add(jugador1);
		jugadores.add(jugador2);

		

		// Selección de filas y columnas por el usuario
		int filas, columnas;
		while (true) {
			System.out.print("Ingrese el número de filas: ");
			filas = scanner.nextInt();
			System.out.print("Ingrese el número de columnas: ");
			columnas = scanner.nextInt();
			if ((filas * columnas) % 2 == 0 && filas > 0 && columnas > 0) {
				break;
			} else {
				System.out.println("El tablero debe tener un número par de cartas y ser mayor a 0. Intente de nuevo.");
			}
		}
		scanner.nextLine(); // Limpiar buffer

		Carta[][] cartas = new Carta[filas][columnas];
		// Inicialización simple de cartas (pares consecutivos)
		char figura = 'A';
		for (int i = 0; i < filas * columnas; i += 2) {
			int f1 = i / columnas;
			int c1 = i % columnas;
			int f2 = (i + 1) / columnas;
			int c2 = (i + 1) % columnas;
			cartas[f1][c1] = new Carta(String.valueOf(figura));
			cartas[f2][c2] = new Carta(String.valueOf(figura));
			figura++;
		}

		Tablero tablero = new Tablero(filas, columnas, cartas);
		ArrayList<Carta> cartasSeleccionadas = new ArrayList<>();
		Controller controller = new Controller(tablero, jugadores, 0, cartasSeleccionadas);

		
		while (!tablero.todasEncontradas()) {
			controller.jugarTurno();
		}

		
		System.out.println("\n¡Juego terminado!");
		for (Jugador j : jugadores) {
			System.out.println(j + ": " + j.getPuntaje() + " puntos");
		}
	}
}
