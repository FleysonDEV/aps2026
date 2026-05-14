import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

class TelaNoticia extends JFrame {
    private int rodadaAtual;
    private double pontuacaoAcumulada;
    private ArrayList<QuestaoQuiz> listaDoRound;

    public TelaNoticia(int rodada, double pontuacao, ArrayList<QuestaoQuiz> lista) {
        this.rodadaAtual = rodada;
        this.pontuacaoAcumulada = pontuacao;
        this.listaDoRound = lista;

        // Pega a questão atual baseada na rodada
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
        JButton btVerdadeiro = new JButton("Verdadeiro");
        JButton btFalso = new JButton("Falso");

        btVerdadeiro.setPreferredSize(new Dimension(140, 50));
        btFalso.setPreferredSize(new Dimension(140, 50));

        painelEscolha.add(btVerdadeiro);
        painelEscolha.add(btFalso);
        add(painelEscolha, BorderLayout.SOUTH);

        // Passam a questao e a lista para a próxima tela
        btVerdadeiro.addActionListener(e -> {
            new TelaJustificativa(questaoAtual, true, rodadaAtual, pontuacaoAcumulada, listaDoRound).setVisible(true);
            this.dispose();
        });

        btFalso.addActionListener(e -> {
            new TelaJustificativa(questaoAtual, false, rodadaAtual, pontuacaoAcumulada, listaDoRound).setVisible(true);
            this.dispose();
        });
    }
}