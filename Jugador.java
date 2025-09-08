public class Jugador {
    private String nombre;
    private int puntaje;
    private boolean turno;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.puntaje = 0;
        this.turno = false;
    }

    public int elegirCarta(){
        return 0;
    }

    public void incrementarPuntaje(){
        this.puntaje++;
    }

    public int getPuntaje(){
        return this.puntaje;
    }

    public boolean esTurno(){
        return this.turno;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
