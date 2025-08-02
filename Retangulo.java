public class Retangulo extends Quadrado {
    private double altura;

    public Retangulo(){
    }

    public Retangulo(double lado, double altura){
        super(lado);
        this.altura = altura;
    }

    @Override
    public void setLado(double lado){
        super.setLado(lado);;
    }

    @Override
    public double getLado(){
        return super.getLado();
    }

    public void setAltura(double altura){
        this.altura = altura;
    }

    public double getAltura(){
        return this.altura;
    }

    @Override
    public double calcularArea(){
        return this.altura * super.getLado();
    }

    @Override
    public double calcularPerimetro(){
        return this.altura*2 + super.getLado() * 2;
    }

    @Override
    public double calcularDiagonal(){
        return Math.sqrt(Math.pow(this.altura, 2) + Math.pow(super.getLado(), 2));
    }
}
