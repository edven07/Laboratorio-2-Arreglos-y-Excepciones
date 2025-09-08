
import java.util.ArrayList;
import java.util.Scanner;


public class Controller {
   private Tablero tablero;
   private ArrayList<Jugador> jugadores;
   private int turnoActual;
   private ArrayList<Carta> cartasSeleccionadas;

   public Controller(Tablero tablero, ArrayList<Jugador> jugadores, int turnoActual, ArrayList<Carta> cartasSeleccionadas) {
        this.tablero = tablero;
        this.jugadores = jugadores;
        this. turnoActual = turnoActual;
        this.cartasSeleccionadas = cartasSeleccionadas;
   }


    // El método iniciarJuego no es necesario, la inicialización se hace en Main


   public void jugarTurno() {
       Jugador jugadorActual = jugadores.get(turnoActual);
       System.out.println("Turno de: " + jugadorActual);
       tablero.mostrarTablero();

       int fila1, col1, fila2, col2;
       Scanner scanner = new Scanner(System.in);

       // Elegir primera carta
       System.out.print("Elige la fila de la primera carta: ");
       fila1 = scanner.nextInt();
       System.out.print("Elige la columna de la primera carta: ");
       col1 = scanner.nextInt();
       Carta carta1 = tablero.getCarta(fila1, col1);
       carta1.voltear();
       cartasSeleccionadas.add(carta1);
       tablero.mostrarTablero();

       // Elegir segunda carta
       System.out.print("Elige la fila de la segunda carta: ");
       fila2 = scanner.nextInt();
       System.out.print("Elige la columna de la segunda carta: ");
       col2 = scanner.nextInt();
       Carta carta2 = tablero.getCarta(fila2, col2);
       carta2.voltear();
       cartasSeleccionadas.add(carta2);
       tablero.mostrarTablero();

       if (carta1.esIgual(carta2) && carta1 != carta2) {
           System.out.println("¡Has encontrado una pareja!");
           carta1.setEncontrada(true);
           carta2.setEncontrada(true);
           jugadorActual.incrementarPuntaje();
       } else {
           System.out.println("No es una pareja. Vuelve a intentarlo.");
           carta1.voltear();
           carta2.voltear();
       }
       cartasSeleccionadas.clear();
       turnoActual = (turnoActual + 1) % jugadores.size();
   }


}
