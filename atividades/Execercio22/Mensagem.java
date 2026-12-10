
package atividades.Execercio22;


public class Mensagem {
    //variaveis
    private String nome;
    //Passagem de dados 
    public Mensagem(String nome) {
        this.nome = nome;
    }
    public void Messagemdeboasvindas(){
        System.out.println("\n|-------Seja bem vindo------|\n"+ nome);
    
    }
    public void Mostrardespedida(){
        System.out.println("vai embora animal "+ nome);    
    }
    public void MostrarErro(){
        System.out.println("Erro:escolheu uma opcao errada");
        System.out.println("Por favor, tente novamente");
    }

    //metodo de negação de bebida a crianças
    public void mostrarErrocriancas(){
        System.out.println("meu querido não podes enjorcar bebidas alcolicas");
    }
}
