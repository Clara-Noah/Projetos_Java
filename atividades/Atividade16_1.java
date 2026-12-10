package atividades;

import java.util.ArrayList;
import java.util.Scanner;

public class Atividade16_1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<String> convidados = new ArrayList<>();

        System.out.println("insira o nome dos participantes da festa:");
        System.out.println("insira sair para terminar  o programa");
        
        while(true){
            String convidado = teclado.nextLine();
            if(convidado.equalsIgnoreCase("sair")){
                break;
            };           
            convidados.add(convidado);                
        }
            
        System.out.println(".....lista de convidados.....");
        for(String festa: convidados){
            System.out.println(festa);
        }
             
        teclado.close();
    }
}
