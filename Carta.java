public class Carta {
   private String figura;
   private boolean visible;
   private boolean encontrada;


   public Carta(String figura) {
       this.figura = figura;
       this.visible = visible;
       this.encontrada = encontrada;
   }
   
   public void voltear() {
       this.visible = !this.visible;
   }

   public boolean esIgual(Carta carta) {
       return this.figura.equals(carta.figura);
   }

   public boolean estaVisible() {
       return this.visible;
   }

   public boolean estaEncontrada() {
       return this.encontrada;
   }

   public void setEncontrada(boolean encontrada) {
       this.encontrada = encontrada;
   }

   @Override
   public String toString() {
       if (visible || encontrada){
        return "[" + figura + "]";
       } else {
        return "[ ]";
       }
   }
}