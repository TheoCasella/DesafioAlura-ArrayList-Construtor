package Classes;

public class ProdutoPerecivel extends Produto{
    private String dataValidade;

    public ProdutoPerecivel(String nome, double preco, int quantidade, String dataValidade) {
        super(nome, preco, quantidade); //O super faz o papel do "this." para os atributos herdados
        this.dataValidade = dataValidade;
    }

    @Override
    public String toString(){
        return super.toString() + " | Data de validade: "+dataValidade;
    }
}
