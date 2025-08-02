public class ContaCorrente {
    private float saldo;

   public ContaCorrente() {
      this.saldo = 0.0F;
   }

   public ContaCorrente(float saldo) {
      this.saldo = saldo;
   }

   public void setSaldo(float saldo) {
      this.saldo = saldo;
   }

   public float getSaldo() {
      return this.saldo;
   }

   public String toString() {
      return "Saldo atual: " + this.saldo;
   }

   public void depositar(float valor) {
      this.saldo += valor;
   }

   public void sacar(float valor) {
      if (this.saldo > 0.0F && valor <= this.saldo) {
         this.saldo = this.saldo - valor - valor * 0.05F;
      }

   }
}
