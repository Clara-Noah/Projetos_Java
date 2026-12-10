package atividades.Execercio22;

public class Bebida {
    private String nome;
    private Double preco;
    private Boolean Acoollica;
    
  
    //construtor com dois parametros
    public String getNome() {
        return nome;
    }
    public Double getPreco() {
        return preco;
    }
    public Boolean isAcoollica() {
        return Acoollica;
    }
    public Bebida(String nome, double preco,Boolean Acoollica) {
        this.nome = nome;   
        this.preco = preco;
        this.Acoollica = Acoollica;
    }
    //getter - Devolve o nome
    
    

    //metodo para mostrar os detalhes das variaveis
    public void mostrarosDetalhes(){
       System.out.println("Nome da bebida: "+ nome);
       System.out.println("preco da bebida: "+ preco);
       if (isAcoollica()) {
           System.out.println("tem alcool");
        }else{
            System.out.println("Nao tem alcool");
        }
        System.out.println("-------------");
        }
    }
