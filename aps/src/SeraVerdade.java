import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;

class SeraVerdadePrincipal extends JFrame {

    public SeraVerdadePrincipal() {
        // Configurações básicas da tela
        setTitle("SeraVerdade - Quiz de Notícias");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Painel do Título
        JLabel Titulo = new JLabel("SeraVerdade", SwingConstants.CENTER);
        Titulo.setFont(new Font("Arial", Font.BOLD, 36));
        Titulo.setBorder(BorderFactory.createEmptyBorder(30, 10, 20, 10));
        add(Titulo, BorderLayout.NORTH);

        // Painel dos Botões
        JPanel painelBotoes = new JPanel();
        painelBotoes.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 15));

        JButton btIniciar = new JButton("Iniciar Jogo");
        JButton btComoJogar = new JButton("Como Jogar");
        JButton btSair = new JButton("Sair");

        Dimension dBotao = new Dimension(150, 40);
        btIniciar.setPreferredSize(dBotao);
        btComoJogar.setPreferredSize(dBotao);
        btSair.setPreferredSize(dBotao);

        painelBotoes.add(btIniciar);
        painelBotoes.add(btComoJogar);
        painelBotoes.add(btSair);
        add(painelBotoes, BorderLayout.CENTER);



        btIniciar.addActionListener(e -> {
            // Banco de 20 notícias
            ArrayList<QuestaoQuiz> bancoManchetes = new ArrayList<>();
            bancoManchetes.add(new QuestaoQuiz("Notícia 1...", true));
            bancoManchetes.add(new QuestaoQuiz("Notícia 2...", false));
            bancoManchetes.add(new QuestaoQuiz("Notícia 3...", false));
            bancoManchetes.add(new QuestaoQuiz("Notícia 4.", false));
            bancoManchetes.add(new QuestaoQuiz("Notícia 5...", false));
            bancoManchetes.add(new QuestaoQuiz("Notícia 6...", false));
            bancoManchetes.add(new QuestaoQuiz("Notícia 7...", false));
            bancoManchetes.add(new QuestaoQuiz("Notícia 8...", false));
            bancoManchetes.add(new QuestaoQuiz("Notícia 9...", false));
            bancoManchetes.add(new QuestaoQuiz("Notícia 10...", false));
            bancoManchetes.add(new QuestaoQuiz("Notícia 11...", false));
            bancoManchetes.add(new QuestaoQuiz("Notícia 12...", false));
            bancoManchetes.add(new QuestaoQuiz("Notícia 13...", false));
            bancoManchetes.add(new QuestaoQuiz("Notícia 14...", false));
            bancoManchetes.add(new QuestaoQuiz("Notícia 15...", false));
            bancoManchetes.add(new QuestaoQuiz("Notícia 16...", false));
            bancoManchetes.add(new QuestaoQuiz("Notícia 17...", false));
            bancoManchetes.add(new QuestaoQuiz("Notícia 18...", false));
            bancoManchetes.add(new QuestaoQuiz("Notícia 19...", false));
            bancoManchetes.add(new QuestaoQuiz("Notícia 20...", false));


            // Aleatorizar e pegar 5 noticias
            Collections.shuffle(bancoManchetes);
            ArrayList<QuestaoQuiz> selecionadas = new ArrayList<>(bancoManchetes.subList(0, 5));

            // Abrir a primeira rodada passando a LISTA de 5 notícias
            new TelaNoticia(1, 0.0, selecionadas).setVisible(true);
            this.dispose();
        });

        btComoJogar.addActionListener(e -> {
            String regras = " REGRAS DO JOGO \n\n" +
                    "1. Cada round possui uma notícia aleatória.\n"+
                    "2. Após responder, você deve justificar sua escolha.\n\n" +
                    " SISTEMA DE PONTOS \n" +
                    "• Acertou e Justificou: 2,0 pts\n" +
                    "• Errou e Justificou: 1,5 pts\n" +
                    "• Acertou (Sem Justificar): 1,0 pt\n" +
                    "• Errou (Sem Justificar): 0,0 pts\n\n" +
                    "Bom game!";

            JOptionPane.showMessageDialog(this, regras, "Instruções", JOptionPane.INFORMATION_MESSAGE);
        });

        btSair.addActionListener(e -> System.exit(0));
    }

}

