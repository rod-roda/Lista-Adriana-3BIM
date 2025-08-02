public class Veiculo {
     private String modelo;
   private double preco;

   public Veiculo() {
   }

   public Veiculo(String modelo, double preco) {
      this.modelo = modelo;
      this.preco = preco;
   }

   public double getPreco() {
      return this.preco;
   }

   public void printDados() {
      System.out.println("Modelo do Veículo: " + this.modelo);
      System.out.println("Preço do Veículo: " + this.preco);
   }
}
