package solarsystemexplorer;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

public class MainMenuFrame extends JFrame {

    private javax.swing.Timer starTimer;
    private int[] starX, starY, starSize;
    private float[] starAlpha;
    private int starCount = 120;

    public MainMenuFrame() {
        setTitle("☀️ Solar System Explorer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 580);
        setLocationRelativeTo(null);
        setResizable(false);

        // Generate random stars
        starX = new int[starCount];
        starY = new int[starCount];
        starSize = new int[starCount];
        starAlpha = new float[starCount];
        for (int i = 0; i < starCount; i++) {
            starX[i] = (int)(Math.random() * 700);
            starY[i] = (int)(Math.random() * 580);
            starSize[i] = (int)(Math.random() * 3) + 1;
            starAlpha[i] = (float)(Math.random());
        }

        // Main background panel
        JPanel mainPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Space background gradient
                GradientPaint bgGradient = new GradientPaint(0, 0, new Color(5, 5, 25),
                        0, getHeight(), new Color(15, 10, 50));
                g2d.setPaint(bgGradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());

                // Draw twinkling stars
                for (int i = 0; i < starCount; i++) {
                    g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, starAlpha[i]));
                    g2d.setColor(Color.WHITE);
                    g2d.fillOval(starX[i], starY[i], starSize[i], starSize[i]);
                }
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));

                // Subtle nebula glow
                RadialGradientPaint nebula = new RadialGradientPaint(
                        new Point(350, 290), 300,
                        new float[]{0f, 1f},
                        new Color[]{new Color(60, 20, 100, 40), new Color(0, 0, 0, 0)}
                );
                g2d.setPaint(nebula);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setOpaque(false);
        setContentPane(mainPanel);

        // --- TITLE PANEL ---
        JPanel titlePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                setOpaque(false);
            }
        };
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(25, 20, 10, 20));

        JLabel titleLabel = new JLabel("☀ SOLAR SYSTEM EXPLORER", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(new Color(255, 210, 50));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Güneş Sistemi Gezegen Bilgi Sistemi", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        subtitleLabel.setForeground(new Color(150, 180, 255));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(80, 80, 180));
        sep.setMaximumSize(new Dimension(600, 2));

        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(6));
        titlePanel.add(subtitleLabel);
        titlePanel.add(Box.createVerticalStrut(15));
        titlePanel.add(sep);

        mainPanel.add(titlePanel, BorderLayout.NORTH);

        // --- PLANET BUTTONS PANEL ---
        JPanel planetPanel = new JPanel(new GridLayout(4, 2, 18, 18)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                setOpaque(false);
            }
        };
        planetPanel.setOpaque(false);
        planetPanel.setBorder(BorderFactory.createEmptyBorder(20, 60, 10, 60));

        String[][] planets = {
            {"☿", "Merkür", "150,150,150"},
            {"♀", "Venüs", "230,180,80"},
            {"🌍", "Dünya", "50,150,255"},
            {"♂", "Mars", "200,80,50"},
            {"♃", "Jüpiter", "210,160,100"},
            {"♄", "Satürn", "200,180,120"},
            {"⛢", "Uranüs", "100,200,220"},
            {"♆", "Neptün", "60,80,220"}
        };

        for (String[] planet : planets) {
            JButton btn = createPlanetButton(planet[0] + "  " + planet[1], planet[2]);
            final String planetName = planet[1];
            btn.addActionListener(e -> {
                PlanetDetailFrame detailFrame = new PlanetDetailFrame(planetName, MainMenuFrame.this);
                detailFrame.setVisible(true);
                MainMenuFrame.this.setVisible(false);
            });
            planetPanel.add(btn);
        }

        mainPanel.add(planetPanel, BorderLayout.CENTER);

        // --- BOTTOM PANEL ---
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                setOpaque(false);
            }
        };
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 20, 20, 20));

        JButton aboutBtn = createBottomButton("🌌  Hakkında", new Color(60, 60, 140));
        aboutBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                "Solar System Explorer\n\nGüneş Sistemi'ndeki 8 gezegenin\nbilgilerini keşfedebileceğiniz\nmasaüstü uygulama.\n\nJava Swing ile geliştirildi.",
                "Hakkında", JOptionPane.INFORMATION_MESSAGE);
        });

        JButton exitBtn = createBottomButton("❌  Çıkış", new Color(140, 40, 40));
        exitBtn.addActionListener(e -> System.exit(0));

        bottomPanel.add(aboutBtn);
        bottomPanel.add(exitBtn);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        // Star twinkle animation
        starTimer = new javax.swing.Timer(80, e -> {
            for (int i = 0; i < starCount; i++) {
                starAlpha[i] += (float)(Math.random() * 0.1 - 0.05);
                if (starAlpha[i] < 0.1f) starAlpha[i] = 0.1f;
                if (starAlpha[i] > 1.0f) starAlpha[i] = 1.0f;
            }
            repaint();
        });
        starTimer.start();
    }

    private JButton createPlanetButton(String text, String rgb) {
        String[] parts = rgb.split(",");
        Color base = new Color(Integer.parseInt(parts[0].trim()),
                               Integer.parseInt(parts[1].trim()),
                               Integer.parseInt(parts[2].trim()));
        Color dark = base.darker().darker();

        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, dark, 0, getHeight(), base.darker());
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);
                g2.setColor(base);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(1, 1, getWidth()-2, getHeight()-2, 18, 18);
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("Arial", Font.BOLD, 15));
        btn.setForeground(Color.WHITE);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(180, 55));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setForeground(new Color(255, 230, 100));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                btn.setForeground(Color.WHITE);
            }
        });

        return btn;
    }

    private JButton createBottomButton(String text, Color baseColor) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, baseColor.darker(), 0, getHeight(), baseColor);
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.setColor(baseColor.brighter());
                g2.setStroke(new BasicStroke(1.2f));
                g2.drawRoundRect(1, 1, getWidth()-2, getHeight()-2, 14, 14);
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(160, 40));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainMenuFrame().setVisible(true);
        });
    }
}
