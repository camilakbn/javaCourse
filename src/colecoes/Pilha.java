package colecoes;

import java.util.ArrayDeque;
import java.util.Deque;

public class Pilha {

    public static void main(String[] args){

        Deque<String> livros = new ArrayDeque<String>();

        livros.add("O Pequeno Príncipe");
        livros.push("Crepúsculo");
        livros.push("O Hobbit");

        for(String livro: livros){
            System.out.println(">>>>" + livro);
        }

        System.out.println(livros);
        System.out.println(livros.peek());
        System.out.println(livros.element());
        System.out.println(livros.poll());
        System.out.println(livros.pop()); //também lança uma exceção quando a pilha está vazia
        System.out.println(livros.remove());
    }
}
