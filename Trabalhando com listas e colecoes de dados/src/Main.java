import Classes.Produto;
import Classes.ProdutoPerecivel;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        //Criando um ArrayList que recebe objetos do tipo Produto
        ArrayList<Produto> listaDeObjetos = new ArrayList<>();

        //Criando objetos do tipo Produto
        Produto baralho = new Produto("baralho", 16.99, 2);
        Produto pao = new Produto("Pão", 4.87, 8);

        //Adicionando objetos na lista criada
        listaDeObjetos.add(baralho);
        listaDeObjetos.add(pao);

        //Imprimindo lista
        System.out.println(listaDeObjetos.toString()); //Imprimindo toda a lista
        System.out.println(listaDeObjetos.size()); //Imprimindo o tamanho da lista
        System.out.println(listaDeObjetos.get(0)); //Imprimindo o objeto '0' da lista

        //Criando objeto do tipo ProdutoPerecivel
        ProdutoPerecivel queijo = new ProdutoPerecivel("Queijo", 3.49, 4, "10/02/2026");

        //Adicionando objeto criado na lista
        listaDeObjetos.add(queijo);

        //Imprimindo a lista
        System.out.println(listaDeObjetos.toString());
    }
}