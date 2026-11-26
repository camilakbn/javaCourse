package colecoes;

import java.util.HashSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class ConjuntoComportado {

    public static void main(String[] args){

        Set<String> lista = new HashSet<String>();

        lista.add("Nome");
        lista.add("Lugar");
        lista.add("Objeto");
        lista.add("Cor");

        System.out.println(lista);

        for(String candidato: lista){
            System.out.println(candidato);
        }

        SortedSet<String> listaAprovados = new TreeSet<String>(); //lista em ordem alfabética

        listaAprovados.add("Ana");
        listaAprovados.add("Pedro");
        listaAprovados.add("Lucas");
        listaAprovados.add("Diana");

        System.out.println(listaAprovados);

        Set<Integer> nums = new HashSet();

        nums.add(1);
        nums.add(2);
        nums.add(3);
        nums.add(4);

        for(int n: nums){
            System.out.println(n);
        }
    }
}
