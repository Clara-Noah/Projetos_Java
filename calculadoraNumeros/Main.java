package calculadoraNumeros;

public class Main {
    public static void main(String[] args) {
        //cria a variavel da calsee
        CalculadoraNumeros calculadorAlunos = new CalculadoraNumeros();
        String nome = "vera";
        
        //chamada de metodo 1 -- classe 'CalculadoraNumeros'
        calculadorAlunos.procurarNumeros();
        //chamada de metodo 2 -- classe 'CalculadoraNumeros'
        calculadorAlunos.mostrarNumeros();
        //chamada de metodo 3 -- classe 'CalculadoraNumeros'
        System.out.println("soma total:"+ calculadorAlunos.calcularsoma());


    }
}
