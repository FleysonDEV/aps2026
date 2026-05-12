import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

class PaginaJustificativa extends JFrame {
    private QuestaoQuiz questaoAtual;
    private boolean escolhaUsuario;
    private int rodada;
    private double pontuacao;
    private ArrayList<QuestaoQuiz> listaDoRound;

    public PaginaJustificativa(QuestaoQuiz questao, boolean escolha, int rodada, double pontuacao, ArrayList<QuestaoQuiz> lista) {
        this.questaoAtual = questao;
        this.escolhaUsuario = escolha;
        this.rodada = rodada;
        this.pontuacao = pontuacao;
        this.listaDoRound = lista;

        setTitle("SeraVerdade - Justificativa - Rodada " + rodada);
        setSize(500, 550); // Aumentei um pouco a altura para caber tudo
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- TOPO: Título ---
        JLabel lblRodada = new JLabel("Por que você acha que é " + (escolhaUsuario ? "Verdadeiro" : "Falso") + "?", SwingConstants.CENTER);
        lblRodada.setFont(new Font("Arial", Font.BOLD, 14));
        lblRodada.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        add(lblRodada, BorderLayout.NORTH);

        // --- CENTRO: Notícia + Justificativas ---
        JPanel painelCentral = new JPanel();
        painelCentral.setLayout(new BoxLayout(painelCentral, BoxLayout.Y_AXIS));
        painelCentral.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Reexibindo o escopo de texto da notícia
        JTextArea areaNoticia = new JTextArea(questaoAtual.manchete);
        areaNoticia.setLineWrap(true);
        areaNoticia.setWrapStyleWord(true);
        areaNoticia.setEditable(false);
        areaNoticia.setFont(new Font("Georgia", Font.ITALIC, 16));
        areaNoticia.setBackground(new Color(240, 240, 240));

        JScrollPane scrollNoticia = new JScrollPane(areaNoticia);
        scrollNoticia.setPreferredSize(new Dimension(400, 80));
        scrollNoticia.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        painelCentral.add(scrollNoticia);

        painelCentral.add(Box.createRigidArea(new Dimension(0, 20))); // Espaço

        // Caixas de Justificativa
        JLabel lblInstrucao = new JLabel("Selecione uma justificativa:");
        lblInstrucao.setAlignmentX(Component.LEFT_ALIGNMENT);
        painelCentral.add(lblInstrucao);

        JCheckBox check1 = new JCheckBox("Justificativa A (Pré-definida)");
        JCheckBox check2 = new JCheckBox("Justificativa B (Pré-definida)");
        JCheckBox check3 = new JCheckBox("Justificativa C (Pré-definida)");
        JCheckBox check4 = new JCheckBox("Justificativa D (Pré-definida)");

        // Adicionando ao painel
        painelCentral.add(check1);
        painelCentral.add(check2);
        painelCentral.add(check3);
        painelCentral.add(check4);

        add(painelCentral, BorderLayout.CENTER);

        // --- BASE: Botão Confirmar ---
        JButton btnConfirmar = new JButton("Confirmar e Prosseguir");
        btnConfirmar.setPreferredSize(new Dimension(100, 45));
        add(btnConfirmar, BorderLayout.SOUTH);

        btnConfirmar.addActionListener(e -> {
            boolean justificou = (check1.isSelected() || check2.isSelected() || check3.isSelected() || check4.isSelected());
            processarFimDeRodada(justificou);
        });
    }

    private void processarFimDeRodada(boolean justificou) {
        double pontosGanhos = 0;
        boolean acertou = (escolhaUsuario == questaoAtual.eVerdadeira);

        // Lógica de pontuação oficial
        if (acertou && justificou) pontosGanhos = 2.0;
        else if (!acertou && justificou) pontosGanhos = 1.5;
        else if (acertou && !justificou) pontosGanhos = 1.0;
        else pontosGanhos = 0.0;

        double novaPontuacaoTotal = this.pontuacao + pontosGanhos;

        if (rodada < 5) {
            new PaginaNoticia(rodada + 1, novaPontuacaoTotal, listaDoRound).setVisible(true);
        } else {
            // Placeholder para a tela final que faremos depois
            JOptionPane.showMessageDialog(this, "Fim das 5 rodadas! Pontuação final: " + novaPontuacaoTotal);
        }
        this.dispose();
    }
}
