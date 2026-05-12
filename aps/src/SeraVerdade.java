import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
class SeraVerdadeHome extends JFrame {

    public SeraVerdadeHome() {
        // Configurações básicas da janela
        setTitle("SeraVerdade - Quiz de Notícias");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Painel do Título
        JLabel lblTitulo = new JLabel("SeraVerdade", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 36));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(30, 10, 20, 10));
        add(lblTitulo, BorderLayout.NORTH);

        // Painel dos Botões
        JPanel painelBotoes = new JPanel();
        painelBotoes.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 15));

        JButton btnIniciar = new JButton("Iniciar Jogo");
        JButton btnComoJogar = new JButton("Como Jogar");
        JButton btnSair = new JButton("Sair");

        Dimension dimBotao = new Dimension(150, 40);
        btnIniciar.setPreferredSize(dimBotao);
        btnComoJogar.setPreferredSize(dimBotao);
        btnSair.setPreferredSize(dimBotao);

        painelBotoes.add(btnIniciar);
        painelBotoes.add(btnComoJogar);
        painelBotoes.add(btnSair);

        add(painelBotoes, BorderLayout.CENTER);

        // Lógica das Ações

        btnIniciar.addActionListener(e -> {
            // 1. Banco de 20 notícias
            ArrayList<QuestaoQuiz> bancoCompleto = new ArrayList<>();
            bancoCompleto.add(new QuestaoQuiz("Notícia 1...", true));
            bancoCompleto.add(new QuestaoQuiz("Notícia 2...", false));
            bancoCompleto.add(new QuestaoQuiz("Notícia 3...", false));
            bancoCompleto.add(new QuestaoQuiz("Notícia 4.", false));
            bancoCompleto.add(new QuestaoQuiz("Notícia 5...", false));
            bancoCompleto.add(new QuestaoQuiz("Notícia 6...", false));
            bancoCompleto.add(new QuestaoQuiz("Notícia 7...", false));
            bancoCompleto.add(new QuestaoQuiz("Notícia 8...", false));
            bancoCompleto.add(new QuestaoQuiz("Notícia 9...", false));
            bancoCompleto.add(new QuestaoQuiz("Notícia 10...", false));
            bancoCompleto.add(new QuestaoQuiz("Notícia 11...", false));
            bancoCompleto.add(new QuestaoQuiz("Notícia 12...", false));
            bancoCompleto.add(new QuestaoQuiz("Notícia 13...", false));
            bancoCompleto.add(new QuestaoQuiz("Notícia 14...", false));
            bancoCompleto.add(new QuestaoQuiz("Notícia 15...", false));
            bancoCompleto.add(new QuestaoQuiz("Notícia 16...", false));
            bancoCompleto.add(new QuestaoQuiz("Notícia 17...", false));
            bancoCompleto.add(new QuestaoQuiz("Notícia 18...", false));
            bancoCompleto.add(new QuestaoQuiz("Notícia 19...", false));
            bancoCompleto.add(new QuestaoQuiz("Notícia 20...", false));


            // 2. Embaralhar e pegar as 5 primeiras
            Collections.shuffle(bancoCompleto);
            ArrayList<QuestaoQuiz> selecionadas = new ArrayList<>(bancoCompleto.subList(0, 5));

            // 3. Abrir a primeira rodada passando a LISTA de 5 notícias
            new PaginaNoticia(1, 0.0, selecionadas).setVisible(true);
            this.dispose();
        });

        btnComoJogar.addActionListener(e -> {
            String regras = "--- REGRAS DO JOGO ---\n\n" +
                    "1. Cada round possui uma notícia aleatória.\n"+
                    "2. Após responder, você deve justificar sua escolha.\n\n" +
                    "--- SISTEMA DE PONTOS ---\n" +
                    "• Acertou + Justificou: 2,0 pts\n" +
                    "• Errou + Justificou: 1,5 pts\n" +
                    "• Acertou (Sem Justificar): 1,0 pt\n" +
                    "• Errou (Sem Justificar): 0,0 pts\n\n" +
                    "Boa sorte!";

            JOptionPane.showMessageDialog(this, regras, "Instruções", JOptionPane.INFORMATION_MESSAGE);
        });

        btnSair.addActionListener(e -> System.exit(0));
    }

}

