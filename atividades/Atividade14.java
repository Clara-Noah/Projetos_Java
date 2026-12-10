package atividades;
public class Atividade14 {
    public static void main(String[] args) {
        
        String [] meses = {"janeiro", "fevereiro", "março", "abril", "maio", "junho", "julho", "agosto", "setembro", "outubro", "novembro", "dezembro"};
        int [] dias = {31,28,31,30,31,30,31,31,30,31,30,31,};
        
        int contador = 0;
        for(String cada_mes: meses) {
                System.out.println("o mês " + cada_mes + " tem " + dias[contador++] + " dias");
        }
    }

}
