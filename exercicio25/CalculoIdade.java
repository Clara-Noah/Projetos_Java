package exercicio25;

public class CalculoIdade {
    private int anoNascimento;
    private int anoAtual;
    private int idade;
    
    //Construtor que faz a ligação entre a class Main e CalculoIdade
    public CalculoIdade(int anoNascimento, int anoAtual) {
        this.anoNascimento = anoNascimento;
        this.anoAtual = anoAtual;
    }

    //Metodo que calcula a idade
    public int calcularIdade(){
        idade = anoAtual - anoNascimento;
        return idade;
    }

    //Get
    public int getAnoNascimento(){
        return anoNascimento;
    }

    public int getAnoAtual(){
        return anoAtual;
    }

    //Set
    public void setAnoNascimento(int anoNascimento){
        this.anoNascimento = anoNascimento;
    }

    public void setAnoAtual(int anoAtual){
        this.anoAtual = anoAtual;
    }
}
