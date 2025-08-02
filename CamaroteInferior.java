public class CamaroteInferior extends VIP {
    private String localizacao;

   public CamaroteInferior(){
   }
   
    public CamaroteInferior(String localizacao, float valorAdicional) {
      super(valorAdicional);
      this.localizacao = localizacao;
   }

   public CamaroteInferior(String localizacao, float valorAdicional, float valor) {
      super(valorAdicional, valor);
      this.localizacao = localizacao;
   }

   public CamaroteInferior(String localizacao) {
      this.localizacao = localizacao;
   }

   public String getLocalizacao() {
      return this.localizacao;
   }

   public void setLocalizacao(String localizacao) {
      this.localizacao = localizacao;
   }

   public void imprimeLocalizacao() {
      System.out.println("Localização do Assento: " + this.localizacao);
   }
}
