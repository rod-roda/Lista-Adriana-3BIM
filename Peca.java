public class Peca {
    private String nome;
    private float custo;
    private float lucro;

    public Peca(){
    }

    public Peca(String nome, float custo, float lucro){
        this.nome = nome;
        this.custo = custo;
        this.lucro = lucro;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setCusto(float custo){
        this.custo = custo;
    }

    public void setLucro(float lucro){
        this.lucro = lucro;
    }

    public String getNome(){
        return this.nome;
    }

    public float getCusto(){
        return this.custo;
    }

    public float getLucro(){
        return this.lucro;
    }

    public float calcularPreco(){
        return this.custo + this.lucro;
    }

    public void exibir(){
        System.out.println("Nome da peça: " + this.nome);
        System.out.println("Custo da peça: " + this.custo);
        System.out.println("Lucro da peça: " + this.lucro);
        System.out.println("Custo final da peça: " + this.calcularPreco());
    }
}
