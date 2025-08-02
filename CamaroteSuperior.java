public class CamaroteSuperior extends VIP {
    private String localizacao;
    private float valorAdicional;

    public CamaroteSuperior(){
    }
    
    public CamaroteSuperior(String localizacao, float valorAdicionalVIP, float valorAdicional) {
      super(valorAdicionalVIP);
      this.localizacao = localizacao;
      this.valorAdicional = valorAdicional;
    }

    public CamaroteSuperior(String localizacao, float valorAdicionalVIP, float valorAdicional, float valor) {
      super(valorAdicionalVIP, valor);
      this.localizacao = localizacao;
      this.valorAdicional = valorAdicional;
    }

    public CamaroteSuperior(String localizacao, float valorAdicional) {
      this.localizacao = localizacao;
      this.valorAdicional = valorAdicional;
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

    public float getValorCamaroteSuperior() {
      return super.getValorVIP() + this.valorAdicional;
    }
}
