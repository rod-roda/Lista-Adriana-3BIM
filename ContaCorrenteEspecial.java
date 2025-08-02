public class ContaCorrenteEspecial extends ContaCorrente {
   private float saldo;
   private float limite;

   public ContaCorrenteEspecial() {
      this.saldo = 0.0F;
      this.limite = 1000.0F;
   }

   public ContaCorrenteEspecial(float saldo, float limite) {
      super(saldo);
      this.saldo = saldo;
      this.limite = limite;
   }

   public String toString() {
      return "Saldo atual: " + this.saldo;
   }

   public float getLimite() {
      return this.limite;
   }

   public void setLimite(float limite) {
      this.limite = limite;
   }

   public void depositar(float valor) {
      this.saldo += valor;
   }

   public void sacar(float valor) {
      valor += valor * 0.01F;
      if (valor <= this.saldo + this.limite) {
         if (this.saldo >= valor) {
            this.saldo -= valor;
         } else {
            this.limite -= valor - this.saldo;
            this.saldo = 0.0F;
         }
      }

   }
}
