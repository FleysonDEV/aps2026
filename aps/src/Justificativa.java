import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

class TelaJustificativa extends JFrame {
    private QuestaoQuiz questaoAtual;
    private boolean escolhaUsuario;
    private int rodada;
    private double pontuacao;
    private ArrayList<QuestaoQuiz> listaDoRound;

    public TelaJustificativa(QuestaoQuiz questao, boolean escolha, int rodada, double pontuacao, ArrayList<QuestaoQuiz> lista) {
        this.questaoAtual = questao;
        this.escolhaUsuario = escolha;
        this.rodada = rodada;
        this.pontuacao = pontuacao;
        this.listaDoRound = lista;

        setTitle("SeraVerdade - Justificativa - Rodada " + rodada);
        setSize(500, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Título
        JLabel lblRodada = new JLabel("Por que você acha que é " + (escolhaUsuario ? "Verdadeiro" : "Falso") + "?", SwingConstants.CENTER);
        lblRodada.setFont(new Font("Arial", Font.BOLD, 14));
        lblRodada.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        add(lblRodada, BorderLayout.NORTH);

        // Notícia mais Justificativas
        JPanel painelCentral = new JPanel();
        painelCentral.setLayout(new BoxLayout(painelCentral, BoxLayout.Y_AXIS));
        painelCentral.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Para aparecer a mesma noticia da tela anterior na justificativa
        JTextArea Noticia = new JTextArea(questaoAtual.manchete);
        Noticia.setLineWrap(true);
        Noticia.setWrapStyleWord(true);
        Noticia.setEditable(false);
        Noticia.setFont(new Font("Georgia", Font.ITALIC, 16));
        Noticia.setBackground(new Color(232, 232, 232));

        JScrollPane scrollNoticia = new JScrollPane(Noticia);
        scrollNoticia.setPreferredSize(new Dimension(400, 80));
        scrollNoticia.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        painelCentral.add(scrollNoticia);

        painelCentral.add(Box.createRigidArea(new Dimension(0, 20)));

        JLabel Instrucao = new JLabel("Selecione uma ou mais justificativas:");
        Instrucao.setAlignmentX(Component.LEFT_ALIGNMENT);
        painelCentral.add(Instrucao);

        // Marcadores das Justificativas
        JCheckBox check1 = new JCheckBox("Justificativa A (Pré-definida)");
        JCheckBox check2 = new JCheckBox("Justificativa B (Pré-definida)");
        JCheckBox check3 = new JCheckBox("Justificativa C (Pré-definida)");
        JCheckBox check4 = new JCheckBox("Justificativa D (Pré-definida)");

        painelCentral.add(check1);
        painelCentral.add(check2);
        painelCentral.add(check3);
        painelCentral.add(check4);

        add(painelCentral, BorderLayout.CENTER);

        // Botão Confirmar
        JButton botaoConfirmar = new JButton("Confirmar Justificativa");
        botaoConfirmar.setPreferredSize(new Dimension(100, 45));
        add(botaoConfirmar, BorderLayout.SOUTH);

        botaoConfirmar.addActionListener(e -> {
            // Verifica se alguma caixa foi selecionada para validar a justificativa
            boolean justificou = (check1.isSelected() || check2.isSelected() || check3.isSelected() || check4.isSelected());
            FimDeRodada(justificou);
        });
    }

    private void FimDeRodada(boolean justificou) {
        double pontosGanhos = 0;
        // Compara a escolha do usuário com o gabarito da questão
        boolean acertou = (escolhaUsuario == questaoAtual.eVerdadeira);

        // Lógica de pontuação solicitada
        if (acertou && justificou) {
            pontosGanhos = 2.0;
        } else if (!acertou && justificou) {
            pontosGanhos = 1.5;
        } else if (acertou && !justificou) {
            pontosGanhos = 1.0;
        } else {
            pontosGanhos = 0.0;
        }

        double somaResultado = this.pontuacao + pontosGanhos;

        if (this.rodada < 5) {
            // Caso não seja a ultima rodada, abre a proxima noticia
            new TelaNoticia(this.rodada + 1, somaResultado, this.listaDoRound).setVisible(true);
        } else {

            new ResultadoPagina(somaResultado).setVisible(true);
        }

        // Fecha a tela de justificativa atual
        this.dispose();
    }
}
