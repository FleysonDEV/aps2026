import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

class PaginaNoticia extends JFrame {
    private int rodadaAtual;
    private double pontuacaoAcumulada;
    private ArrayList<QuestaoQuiz> listaDoRound;

    public PaginaNoticia(int rodada, double pontuacao, ArrayList<QuestaoQuiz> lista) {
        this.rodadaAtual = rodada;
        this.pontuacaoAcumulada = pontuacao;
        this.listaDoRound = lista;

        // Pega a questão atual baseada na rodada (rodada 1 = índice 0)
        QuestaoQuiz questaoAtual = listaDoRound.get(rodadaAtual - 1);

        setTitle("SeraVerdade - Rodada " + rodadaAtual + " de 5");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel lblInstrucao = new JLabel("A notícia abaixo é verdadeira ou falsa?", SwingConstants.CENTER);
        lblInstrucao.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblInstrucao, BorderLayout.NORTH);

        JTextArea areaNoticia = new JTextArea(questaoAtual.manchete);
        areaNoticia.setLineWrap(true);
        areaNoticia.setWrapStyleWord(true);
        areaNoticia.setEditable(false);
        areaNoticia.setFont(new Font("Georgia", Font.PLAIN, 18));

        JScrollPane scrollPane = new JScrollPane(areaNoticia);
        add(scrollPane, BorderLayout.CENTER);

        JPanel painelEscolha = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));
        JButton btnVerdadeiro = new JButton("Verdadeiro");
        JButton btnFalso = new JButton("Falso");

        btnVerdadeiro.setPreferredSize(new Dimension(140, 50));
        btnFalso.setPreferredSize(new Dimension(140, 50));

        painelEscolha.add(btnVerdadeiro);
        painelEscolha.add(btnFalso);
        add(painelEscolha, BorderLayout.SOUTH);

        // Ações: Passam a QUESTÃO e a LISTA para a próxima tela
        btnVerdadeiro.addActionListener(e -> {
            new PaginaJustificativa(questaoAtual, true, rodadaAtual, pontuacaoAcumulada, listaDoRound).setVisible(true);
            this.dispose();
        });

        btnFalso.addActionListener(e -> {
            new PaginaJustificativa(questaoAtual, false, rodadaAtual, pontuacaoAcumulada, listaDoRound).setVisible(true);
            this.dispose();
        });
    }
}