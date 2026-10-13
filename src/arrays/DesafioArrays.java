package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class DesafioArrays {

    public static void main(String[] args){
        /*calcular a media das notas de um aluno
        * o usuário vai passar a informação para você
        * 1a pergunta: quantas notas você quer informar?
        * criar um array de x posições
        * criar 2 laços for:
        * 1o, armazenar as notas no array
        * 2o, usar foreach, somar as notas
        * apresentar a média*/

        Scanner scanner = new Scanner(System.in);

        int qtdNotas;
        double somaNotas = 0;
        double media;

        System.out.println("Quantas notas você quer informar? ");
        qtdNotas = scanner.nextInt();

        double[] notasAluno = new double[qtdNotas];

        for(int i = 0; i < notasAluno.length; i++){
            System.out.println("Digite a nota " + (i+1) + " do aluno: ");
            notasAluno[i] = scanner.nextDouble();
        }

        System.out.println("Imprimindo as notas do aluno...");

        System.out.println(Arrays.toString(notasAluno));

        System.out.println("Imprimindo as notas do aluno de outro modo...");

        for(double nota: notasAluno){
            System.out.print(nota + " ");
            somaNotas += nota;
        }

        media = somaNotas / notasAluno.length;

        System.out.println("\nA média das notas do aluno é " + media);

        scanner.close();
    }
}
