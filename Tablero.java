public class Tablero {
    private int filas;
    private int columnas;
    private Carta[][] cartas;

    public Tablero(int filas, int columnas, Carta[][] cartas) {
        this.filas = filas;
        this.columnas = columnas;
        this.cartas = cartas;
    }

    public void colocarCartas(){

    }

    public void mostrarTablero(){
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print(cartas[i][j] + " ");
            }
            System.out.println();
        }
    }

    public Carta getCarta(int filas, int columnas){
        return cartas[filas][columnas];
    }

    public boolean todasEncontradas(){
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (!cartas[i][j].estaEncontrada()){
                    return false;
                }
            }
        }
        return true;
    }
}
