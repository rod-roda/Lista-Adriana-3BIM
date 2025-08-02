public class VIP extends Ingresso {
    private float valorAdicional;

   public VIP(float valorAdicional) {
      this.valorAdicional = valorAdicional;
   }

   public VIP(float valorAdicional, float valor) {
      super(valor);
      this.valorAdicional = valorAdicional;
   }

   public VIP() {
      super(25.0F);
      this.valorAdicional = 50.0F;
   }

   public void setValorAdicional(float valorAdicional) {
      this.valorAdicional = valorAdicional;
   }

   public float getValorAdicional() {
      return this.valorAdicional;
   }

   public float getValorVIP() {
      return super.getValor() + this.valorAdicional;
   }
}
