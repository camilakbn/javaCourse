package colecoes;

import java.util.LinkedList;
import java.util.Queue;

public class Fila {

    public static void main(String[] args){

        Queue<String> fila = new LinkedList<>();

        /*
        * add e offer adicionam elementos na fila
        * a diferença é o comportamento quando a fila está cheia
        * o add lança uma exceção
        * e o offer returna um false
        * */

        fila.add("Ana");
        fila.offer("Bia");
        fila.offer("Carlos");
        fila.offer("Daniel");
        fila.offer("Rafaela");
        fila.add("Gui");

        /*
        * peek e element retornam um elemento da fila
        * mas não retiram o elemento da fila
        * a diferença é que quando a fila está vazia
        * o peek gera um valor null enquanto
        * o element lança uma exceção
        * */

        System.out.println(fila.peek());
        System.out.println(fila.peek());
        System.out.println(fila.element());

        //fila.clear();
        //fila.size();
        //fila.isEmpty();
        //fila.contains(...);

        System.out.println(fila.poll()); //retorna o primeiro elemento da fila e remove
        System.out.println(fila.remove());
        System.out.println(fila.poll());
        System.out.println(fila.poll());
        System.out.println(fila.poll());
        System.out.println(fila.poll());
        System.out.println(fila.poll()); //quando não há itens na fila, ele retorna null

        //se chama o remove quando a fila está vazia, ele lança uma exceção


    }
}
