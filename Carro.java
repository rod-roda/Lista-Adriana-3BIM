public class Carro extends Veiculo {
    private double km;

    public Carro(){
    }
    
    public Carro(String modelo, double preco, double km) {
        super(modelo, preco);
        this.km = km;
    }

    public double getPreco() {
        return super.getPreco();
    }

    public void setKm(double km) {
        if (km > 0.0) {
            this.km = km;
        }
    }
}
