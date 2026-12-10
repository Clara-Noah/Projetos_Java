package atividades.Execercio22;
public class Encomenda {

    //atributos privados
    private double total;
    private int quantidadeProdutos;
    private double preco;

    //construtor
    public Encomenda() {
    }
    
    public Encomenda(double total, int quantidadeProdutos) {
        this.total = 0;
        this.quantidadeProdutos = 0;
    }
    
    public double getTotal() {
        return total;
    }
    
    public double getPreco() {
        return preco;
    }
    
    public int getQuantidadeProdutos() {
        return quantidadeProdutos;
    }

    //adicionar etodo produto
    public void adicionarProduto(double preco, int quantidade){
        if(preco > 0 && quantidade > 0){
            total += preco*quantidade;
            quantidadeProdutos += quantidade;
        }else{
            System.out.println("preço ou quantidade inválidos");
        }
    }

    //metodo que mostra a quantidade de produtos e o total
    public void mostrarResumo(){
        System.out.println("==========resumo da encomenda==========");
        System.out.println("quantidade de produtos:   " + quantidadeProdutos);
        System.out.printf("total a pagar:  %.2f euros%n", total);
    }
}
