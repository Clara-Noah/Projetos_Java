package atividades.Execercio22.graphicTest;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;


public class GraphicTest {

    public static void main(String[] args) {
        
        //criar a janela
        JFrame janela = new JFrame();
    
        // defenir dimensões da janela
        janela.setSize(500, 300);

        //definir titulo da janela
        janela.setTitle("a minha primeira janela");

        //centrar a janela
        janela.setLocationRelativeTo(null);

        //permite ao contentor gerir a posição dos componentes
        //null faz com que os componentes sejam independentes
        janela.setLayout(null);


        //impedir que a janela seja redimensionada
        janela.setResizable(false);

        //permite terminar o programa ao fechar a janela
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //criar um texto
        JLabel texto = new JLabel("testar o texto");

        //poscionar texto
        texto.setBounds(100, 30, 200, 30);

        //adicionar texto á janela
        janela.add(texto);

        //criar botão
        JButton botao = new JButton("clica aqui");
        botao.setBounds(50, 80, 2, 2);

        //adicionar o botão á janela
        janela.add(botao);

        //apresentar a janela
        janela.setVisible(true);


    }
}
