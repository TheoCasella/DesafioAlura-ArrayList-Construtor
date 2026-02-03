package Classes;

import java.util.ArrayList;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    //Construtor
    public Produto(String nome, double preco, int quantidade){
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public String toString(){
        return String.format("Nome: "+nome+" | Preço: "+preco+" | Quantidade: "+quantidade);
    }
}
