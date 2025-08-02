public class Moto extends Veiculo {
    private int ano;

   public Moto(){
   }
   
    public Moto(String modelo, double preco, int ano) {
      super(modelo, preco);
      this.ano = ano;
   }

   public double getPreco() {
      return super.getPreco();
   }

   public void setAno(int ano) {
      if (ano >= 1886) {
         this.ano = ano;
      }

   }
}
