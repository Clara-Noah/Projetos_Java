package atividades;
public class Exercicios_aleatorios {
    public static void main(String[] args) {
        System.out.println(idade(2024, 1945));
    }

    public static int idade( int AnoAtual, int AnoNascimento){
        int idade = AnoAtual - AnoNascimento;

        return idade;
    }

}
