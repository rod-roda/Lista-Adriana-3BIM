public class PecaImportada extends Peca {
    private float taxaImportacao;
    private float taxaFrete;

    public PecaImportada(){
    }

    public PecaImportada(String nome, float custo, float lucro, float taxaImportacao, float taxaFrete) {
        super(nome, custo, lucro);
        this.taxaImportacao = taxaImportacao;
        this.taxaFrete = taxaFrete;
    }

    public void setTaxaImportacao(float taxaImportacao){
        this.taxaImportacao = taxaImportacao;
    }

    public void setTaxaFrete(float taxaFrete){
        this.taxaFrete = taxaFrete;
    }

    public float getTaxaImportacao(){
        return this.taxaImportacao;
    }

    public float getTaxaFrete(){
        return this.taxaFrete;
    }

    @Override
    public float calcularPreco(){
        return super.getCusto() + super.getLucro() + this.taxaFrete + this.taxaImportacao;
    }

    @Override
    public void exibir(){
        System.out.println("Nome da peça: " + super.getNome());
        System.out.println("Custo da peça: " + super.getCusto());
        System.out.println("Lucro da peça: " + super.getLucro());
        System.out.println("Taxa de Importação da peça: " + this.taxaImportacao);
        System.out.println("Taxa de Frete da peça: " + this.taxaFrete);
        System.out.println("Custo final da peça: " + this.calcularPreco());
    }

}
