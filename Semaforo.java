import javax.swing.*;
import java.awt.*;

/**
 * Tela do semaforo (Swing).
 *
 * - PainelCirculos e um JPanel customizado que sobrescreve paintComponent
 *   para desenhar os 3 circulos (nao usa 3 JLabels prontos).
 * - O ActionListener do botao "Avancar" so chama logica.avancar() e
 *   atualiza a tela — nenhuma regra de negocio (qual e o proximo estado,
 *   ciclo, etc.) mora aqui, isso e responsabilidade de LogicaSemaforo.
 */
public class Semaforo extends JFrame {

    private final LogicaSemaforo logica = new LogicaSemaforo();
    private final PainelCirculos painelCirculos = new PainelCirculos();
    private final JLabel labelEstado = new JLabel("", SwingConstants.CENTER);

    public Semaforo() {
        super("Semaforo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(0, 12));

        labelEstado.setFont(labelEstado.getFont().deriveFont(Font.BOLD, 20f));
        labelEstado.setBorder(BorderFactory.createEmptyBorder(12, 0, 0, 0));
        add(labelEstado, BorderLayout.NORTH);

        add(painelCirculos, BorderLayout.CENTER);

        JButton botaoAvancar = new JButton("Avançar");
        botaoAvancar.setFont(botaoAvancar.getFont().deriveFont(16f));
        botaoAvancar.addActionListener(e -> {
            logica.avancar();
            atualizarTela();
        });
        JPanel painelBotao = new JPanel();
        painelBotao.add(botaoAvancar);
        add(painelBotao, BorderLayout.SOUTH);

        atualizarTela();

        pack();
        setLocationRelativeTo(null);
    }

    private void atualizarTela() {
        String estado = logica.estadoAtual();
        labelEstado.setText(estado);
        painelCirculos.setEstadoAtual(estado);
    }

    /**
     * JPanel customizado: desenha os 3 circulos do semaforo via
     * paintComponent. Apenas o circulo do estado atual aparece aceso
     * (colorido); os outros ficam apagados (cinza).
     */
    private static class PainelCirculos extends JPanel {

        private static final int DIAMETRO = 90;
        private static final int ESPACAMENTO = 20;

        private static final Color CINZA_APAGADO = new Color(90, 90, 90);
        private static final Color VERMELHO_ACESO = new Color(220, 20, 20);
        private static final Color AMARELO_ACESO = new Color(240, 200, 0);
        private static final Color VERDE_ACESO = new Color(0, 170, 60);

        private String estadoAtual = "VERMELHO";

        PainelCirculos() {
            setBackground(new Color(30, 30, 30));
            setPreferredSize(new Dimension(160, 3 * DIAMETRO + 4 * ESPACAMENTO));
        }

        void setEstadoAtual(String estado) {
            this.estadoAtual = estado;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int x = (getWidth() - DIAMETRO) / 2;
            int y = ESPACAMENTO;

            desenharCirculo(g2, x, y, "VERMELHO", VERMELHO_ACESO);
            y += DIAMETRO + ESPACAMENTO;
            desenharCirculo(g2, x, y, "AMARELO", AMARELO_ACESO);
            y += DIAMETRO + ESPACAMENTO;
            desenharCirculo(g2, x, y, "VERDE", VERDE_ACESO);
        }

        private void desenharCirculo(Graphics2D g2, int x, int y, String estadoDoCirculo, Color corAcesa) {
            boolean aceso = estadoDoCirculo.equals(estadoAtual);
            g2.setColor(aceso ? corAcesa : CINZA_APAGADO);
            g2.fillOval(x, y, DIAMETRO, DIAMETRO);
            g2.setColor(Color.BLACK);
            g2.drawOval(x, y, DIAMETRO, DIAMETRO);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Semaforo tela = new Semaforo();
            tela.setVisible(true);
        });
    }
}
