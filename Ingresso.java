public class Ingresso {
    private float valor;

   public Ingresso() {
      this.setValor(500.0F);
   }

   public Ingresso(float valor) {
      this.setValor(valor);
   }

   public void setValor(float valor) {
      this.valor = valor;
   }

   public float getValor() {
      return this.valor;
   }

   public void imprimeValor() {
      System.out.println("Valor do Ingresso: " + this.valor);
   }
}
