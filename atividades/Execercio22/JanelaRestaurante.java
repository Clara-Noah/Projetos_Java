package atividades.Execercio22;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.util.Locale;
import java.awt.event.ActionEvent;

public class JanelaRestaurante {
    
    //metodo que permite desenhar a GUI
    public void criarJanela(Entrada e1, Entrada e2, Pratocarne pc1, Pratocarne pc2, Pratopeixe pp1, Pratopeixe pp2, Sobremesa s1, Sobremesa s2, Bebida b1, Bebida b2) {
        
        //criar a janela
        JFrame janela = new JFrame("restaurante monumental do java");
    
        // defenir dimensões da janela
        janela.setSize(600, 450);


        //permite terminar o programa ao fechar a janela
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        //permite ao contentor gerir a posição dos componentes
        //null faz com que os componentes sejam independentes
        janela.setLayout(null);


        //centrar a janela
        janela.setLocationRelativeTo(null);

        //criar um texto
        JLabel mensagem = new JLabel("Bem-vindo ao restaurante monumental do java");

        //poscionar texto
        mensagem.setBounds(160, 10, 300, 30);

        //adicionar texto á janela
        janela.add(mensagem);
        
        //impedir que a janela seja redimensionada
        janela.setResizable(false);



        //criar botão
        JButton botao1 = new JButton("Entradas");
            botao1.setBounds(70, 80, 200, 30);
            janela.add(botao1);
            botao1.setEnabled(false);

        JButton botao2 = new JButton("Prato de Carne");
            botao2.setBounds(320, 80, 200, 30);
            janela.add(botao2);
            botao2.setEnabled(false);

        JButton botao3 = new JButton("Prato de Peixe");
            botao3.setBounds(70, 120, 200, 30);
            janela.add(botao3);
            botao3.setEnabled(false);

        JButton botao4 = new JButton("Sobremesas");
            botao4.setBounds(320, 120, 200, 30);
            janela.add(botao4);
            botao4.setEnabled(false);

        JButton botao5 = new JButton("bebidas");
            botao5.setBounds(70, 160, 200, 30);
            janela.add(botao5);
            botao5.setVisible(false);


        JButton botaosair = new JButton("sair");
            botaosair.setBounds(410, 320, 100, 30);
            janela.add(botaosair);

        JLabel nome = new JLabel("nome: ");
            nome.setBounds(50, 310, 50, 40);

        JLabel idade = new JLabel("idade: ");
            idade.setBounds(50, 350, 50, 40);

        JTextField InserirNome = new JTextField();
            InserirNome.setBounds(100, 310, 200, 40);

        JTextField inserirIdade = new JTextField();
            inserirIdade.setBounds(100, 360, 200, 40);

        JButton validar = new JButton("validar");
            validar.setBounds(400, 360, 120, 40);

        janela.add(InserirNome);
        janela.add(inserirIdade);
        janela.add(nome);
        janela.add(idade);
        janela.add(validar);

        //interagir com o botão sair
        botaosair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                janela.dispose();
            }
        });

        //interagir com o botão validar
        validar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String nome = InserirNome.getText().trim();

                mensagem.setText("bem-vindo restaurante monumental do java: " + nome);

                botao1.setEnabled(false);
                botao2.setEnabled(false);
                botao3.setEnabled(false);
                botao4.setEnabled(false);
                botao5.setVisible(false);

        
                if(nome.isEmpty()){
                     JOptionPane.showMessageDialog(janela, "não pode entrar sem inserir o Nome!", "Alerta", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                               
                try{
                    int idadeObtida = Integer.parseInt(inserirIdade.getText().trim());

                    //verificar os parametros da idade
                    if(idadeObtida < 0 || idadeObtida > 120 ){
                        JOptionPane.showMessageDialog(janela, "idade fora dos parametros", "Alerta", JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    //mudar a mensagem do JLabel
                    Mensagem mensagemBoasVindas = new Mensagem(nome);
                    mensagemBoasVindas.Messagemdeboasvindas();
                    mensagem.setText("bem-vindo restaurante monumental do java: " + nome);
                        
                    janela.add(mensagem);
                        
                    //ativar os botoes
                    botao1.setEnabled(true);
                    botao2.setEnabled(true);
                    botao3.setEnabled(true);
                    botao4.setEnabled(true);
                    
                    
                    //verificar idade
                    if(idadeObtida >= 18){
                        botao5.setVisible(true);
                    }else{
                        botao5.setVisible(false);
                    }
                }catch(java.lang.NumberFormatException naoNumeroInteiro){
                    JOptionPane.showMessageDialog(janela, "verifique a idade inserida", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        botao1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                CriarJanelaEntradas(e1, e2);
            }
        });

         botao2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                CriarJanelaPratoCarne(pc1, pc2);
            }
        });

        botao3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                CriarJanelaPratoPeixe(pp1, pp2);
            }
        });

         botao4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                CriarJanelaSobremesa(s1, s2);
            }
        });

        botao5.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                CriarJanelaBebidas(b1, b2);
            }
        });

        //apresentar a janela
        janela.setVisible(true);
    }


    public void CriarJanelaEntradas(Entrada e1, Entrada e2){
        //criar janela secundaria
        JFrame janelaEntradas = new JFrame("Entradas");
        janelaEntradas.setSize(400, 300);
        janelaEntradas.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        janelaEntradas.setLayout(null);
        janelaEntradas.setLocationRelativeTo(null);

        //titulo
        JLabel titulo = new JLabel("Entradas disponiveis:  ");
        titulo.setBounds(10, 20, 380, 30);
        titulo.setHorizontalAlignment(JLabel.CENTER);  //alinha o texto ao centro

        //primeira entrada
        JButton btnEntrada1 = new JButton(e1.getNome() + ":  " + String.format(Locale.forLanguageTag("pt-PT"), "%.2f", e1.getPreco()) + "€");
        //                                                            formata a string,               %.2f especifica o formato, getPreco é o valor a formatar
        btnEntrada1.setBounds(70, 70, 250, 40);

        //segunda entrada
        JButton btnEntrada2 = new JButton(e2.getNome() + ":  " + String.format(Locale.forLanguageTag("pt-PT"), "%.2f", e2.getPreco()) + "€");
        btnEntrada2.setBounds(70, 120, 250, 40);

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(90, 210, 200, 40);
        
        //atibuir evento ao btnvoltar
        btnVoltar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                janelaEntradas.dispose();
            }
        });

        janelaEntradas.add(titulo);
        janelaEntradas.add(btnEntrada1);
        janelaEntradas.add(btnEntrada2);
        janelaEntradas.add(btnVoltar);

        janelaEntradas.setVisible(true);
    }

    public void CriarJanelaPratoCarne(Pratocarne pc1, Pratocarne pc2){
        //criar janela secundaria
        JFrame janelaPC = new JFrame("Prato Carne");
        janelaPC.setSize(400, 300);
        janelaPC.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        janelaPC.setLayout(null);
        janelaPC.setLocationRelativeTo(null);

        //titulo
        JLabel titulo = new JLabel("Prato Carne disponiveis:  ");
        titulo.setBounds(10, 20, 380, 30);
        titulo.setHorizontalAlignment(JLabel.CENTER);  //alinha o texto ao centro

        //primeira entrada
        JButton btnPC1 = new JButton(pc1.getNome() + ":  " + String.format(Locale.forLanguageTag("pt-PT"), "%.2f", pc1.getPreco()) + "€");
        btnPC1.setBounds(70, 70, 250, 40);

        //segunda entrada
        JButton btnPC2 = new JButton(pc2.getNome() + ":  " + String.format(Locale.forLanguageTag("pt-PT"), "%.2f", pc2.getPreco()) + "€");
        btnPC2.setBounds(70, 120, 250, 40);

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(90, 210, 200, 40);
        
        //atibuir evento ao btnvoltar
        btnVoltar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                janelaPC.dispose();
            }
        });

        janelaPC.add(titulo);
        janelaPC.add(btnPC1);
        janelaPC.add(btnPC2);
        janelaPC.add(btnVoltar);

        janelaPC.setVisible(true);
    }

    public void CriarJanelaPratoPeixe(Pratopeixe pp1, Pratopeixe pp2){
        //criar janela secundaria
        JFrame janelaPP = new JFrame("Prato Peixe");
        janelaPP.setSize(400, 300);
        janelaPP.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        janelaPP.setLayout(null);
        janelaPP.setLocationRelativeTo(null);

        //titulo
        JLabel titulo = new JLabel("Prato Peixe disponiveis:  ");
        titulo.setBounds(10, 20, 380, 30);
        titulo.setHorizontalAlignment(JLabel.CENTER);  //alinha o texto ao centro

        //primeira entrada
        JButton btnPP1 = new JButton(pp1.getNome() + ":  " + String.format(Locale.forLanguageTag("pt-PT"), "%.2f", pp1.getPreco()) + "€");
        btnPP1.setBounds(70, 70, 250, 40);

        //segunda entrada
        JButton btnPP2 = new JButton(pp2.getNome() + ":  " + String.format(Locale.forLanguageTag("pt-PT"), "%.2f", pp2.getPreco()) + "€");
        btnPP2.setBounds(70, 120, 250, 40);

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(90, 210, 200, 40);
        
        //atibuir evento ao btnvoltar
        btnVoltar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                janelaPP.dispose();
            }
        });

        janelaPP.add(titulo);
        janelaPP.add(btnPP1);
        janelaPP.add(btnPP2);
        janelaPP.add(btnVoltar);

        janelaPP.setVisible(true);
    }

    public void CriarJanelaSobremesa(Sobremesa s1, Sobremesa s2){
        //criar janela secundaria
        JFrame janelaS = new JFrame("sobremesas");
        janelaS.setSize(400, 300);
        janelaS.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        janelaS.setLayout(null);
        janelaS.setLocationRelativeTo(null);

        //titulo
        JLabel titulo = new JLabel("Sobremesas disponiveis:  ");
        titulo.setBounds(10, 20, 380, 30);
        titulo.setHorizontalAlignment(JLabel.CENTER);  //alinha o texto ao centro

        //primeira entrada
        JButton btnS1 = new JButton(s1.getNome() + ":  " + String.format(Locale.forLanguageTag("pt-PT"), "%.2f", s1.getPreco()) + "€");
        btnS1.setBounds(70, 70, 250, 40);

        //segunda entrada
        JButton btnS2 = new JButton(s2.getNome() + ":  " + String.format(Locale.forLanguageTag("pt-PT"), "%.2f", s2.getPreco()) + "€");
        btnS2.setBounds(70, 120, 250, 40);

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(90, 210, 200, 40);
        
        //atibuir evento ao btnvoltar
        btnVoltar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                janelaS.dispose();
            }
        });

        janelaS.add(titulo);
        janelaS.add(btnS1);
        janelaS.add(btnS2);
        janelaS.add(btnVoltar);

        janelaS.setVisible(true);
    }

    public void CriarJanelaBebidas(Bebida b1, Bebida b2){
        //criar janela secundaria
        JFrame janelaB = new JFrame("Bebidas");
        janelaB.setSize(400, 300);
        janelaB.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        janelaB.setLayout(null);
        janelaB.setLocationRelativeTo(null);

        //titulo
        JLabel titulo = new JLabel("bebidas disponiveis:  ");
        titulo.setBounds(10, 20, 380, 30);
        titulo.setHorizontalAlignment(JLabel.CENTER);  //alinha o texto ao centro

        //primeira entrada
        JButton btnB1 = new JButton(b1.getNome() + ":  " + String.format(Locale.forLanguageTag("pt-PT"), "%.2f", b1.getPreco()) + "€");
        btnB1.setBounds(70, 70, 250, 40);

        //segunda entrada
        JButton btnB2 = new JButton(b2.getNome() + ":  " + String.format(Locale.forLanguageTag("pt-PT"), "%.2f", b2.getPreco()) + "€");
        btnB2.setBounds(70, 120, 250, 40);

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(90, 210, 200, 40);
        
        //atibuir evento ao btnvoltar
        btnVoltar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                janelaB.dispose();
            }
        });

        janelaB.add(titulo);
        janelaB.add(btnB1);
        janelaB.add(btnB2);
        janelaB.add(btnVoltar);

        janelaB.setVisible(true);
    }
}
