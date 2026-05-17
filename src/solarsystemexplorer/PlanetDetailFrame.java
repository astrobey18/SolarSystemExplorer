package solarsystemexplorer;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.util.HashMap;
import java.util.Map;

public class PlanetDetailFrame extends JFrame {

    private String planetName;
    private JFrame parentFrame;
    private javax.swing.Timer rotateTimer;
    private float rotateAngle = 0;
    private Color planetColor;

    // Planet data: name -> {distance, orbit, temp, diameter, moons, description}
    private static final Map<String, String[]> PLANET_DATA = new HashMap<>();

    static {
        PLANET_DATA.put("Merkür", new String[]{
            "57.9 milyon km", "88 Dünya günü", "-180 / +430°C",
            "4,879 km", "0",
            "Güneş'e en yakın gezegen olan Merkür, atmosferi olmadığı\n" +
            "için gündüz ve gece arasında büyük sıcaklık farkı yaşar.\n" +
            "Yüzeyi Ay'a benzer kraterlere sahiptir."
        });
        PLANET_DATA.put("Venüs", new String[]{
            "108.2 milyon km", "225 Dünya günü", "+462°C (ortalama)",
            "12,104 km", "0",
            "Güneş Sistemi'nin en sıcak gezegenidir. Yoğun CO₂ atmosferi\n" +
            "sera etkisi yaratır. Gökyüzünden sonra en parlak doğal cisimdir.\n" +
            "Dünya'ya en yakın boyuttaki gezegendir."
        });
        PLANET_DATA.put("Dünya", new String[]{
            "149.6 milyon km", "365.25 Dünya günü", "+15°C (ortalama)",
            "12,742 km", "1 (Ay)",
            "Bilinen tek yaşam barındıran gezegendir. Yüzeyinin %71'i\n" +
            "su ile kaplıdır. Koruyucu manyetik alanı ve atmosferi sayesinde\n" +
            "canlı yaşamı mümkün kılmaktadır."
        });
        PLANET_DATA.put("Mars", new String[]{
            "227.9 milyon km", "687 Dünya günü", "-60°C (ortalama)",
            "6,779 km", "2 (Phobos, Deimos)",
            "Kırmızı Gezegen olarak bilinir; rengini yüzeyindeki\n" +
            "demir oksitten alır. Güneş Sistemi'nin en yüksek dağı\n" +
            "Olympus Mons Mars'ta yer almaktadır."
        });
        PLANET_DATA.put("Jüpiter", new String[]{
            "778.5 milyon km", "11.9 Dünya yılı", "-110°C (bulut üstü)",
            "139,820 km", "95",
            "Güneş Sistemi'nin en büyük gezegenidir. Dev Kırmızı Leke\n" +
            "adı verilen fırtınası 350 yıldır devam etmektedir.\n" +
            "Avrupa adlı uydusu yaşam için potansiyel barındırır."
        });
        PLANET_DATA.put("Satürn", new String[]{
            "1.43 milyar km", "29.5 Dünya yılı", "-140°C (ortalama)",
            "116,460 km", "146",
            "Çarpıcı halka sistemiyle tanınan bu gaz devi,\n" +
            "halkaları buz ve kayadan oluşur. Titan adlı uydusu\n" +
            "kalın bir atmosfere sahip olup yaşam araştırmalarının odağındadır."
        });
        PLANET_DATA.put("Uranüs", new String[]{
            "2.87 milyar km", "84 Dünya yılı", "-195°C (ortalama)",
            "50,724 km", "28",
            "Güneş Sistemi'nde yatık eksende dönen tek gezegendir;\n" +
            "eksen eğikliği 98 derecedir. Buz devi olarak sınıflandırılır\n" +
            "ve mavi-yeşil rengi metan gazından kaynaklanır."
        });
        PLANET_DATA.put("Neptün", new String[]{
            "4.5 milyar km", "165 Dünya yılı", "-200°C (ortalama)",
            "49,244 km", "16",
            "Güneş Sistemi'nin Güneş'e en uzak gezegenidir. Rüzgar\n" +
            "hızı saatte 2,100 km'yi aşabilir. Triton adlı büyük uydusu\n" +
            "gezegenin aksine döndüğü için yakalanmış bir cisim olabilir."
        });
    }

    private static final Map<String, Color> PLANET_COLORS = new HashMap<>();
    static {
        PLANET_COLORS.put("Merkür", new Color(160, 160, 160));
        PLANET_COLORS.put("Venüs", new Color(230, 190, 90));
        PLANET_COLORS.put("Dünya", new Color(50, 140, 255));
        PLANET_COLORS.put("Mars", new Color(210, 80, 50));
        PLANET_COLORS.put("Jüpiter", new Color(200, 150, 90));
        PLANET_COLORS.put("Satürn", new Color(210, 190, 130));
        PLANET_COLORS.put("Uranüs", new Color(100, 200, 220));
        PLANET_COLORS.put("Neptün", new Color(60, 80, 220));
    }

    public PlanetDetailFrame(String planetName, JFrame parentFrame) {
        this.planetName = planetName;
        this.parentFrame = parentFrame;
        this.planetColor = PLANET_COLORS.getOrDefault(planetName, Color.GRAY);

        setTitle("🪐 " + planetName + " - Detay Bilgisi");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(750, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        // Background panel
        JPanel mainPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint bg = new GradientPaint(0, 0, new Color(5, 5, 25),
                        getWidth(), getHeight(), new Color(20, 10, 55));
                g2.setPaint(bg);
                g2.fillRect(0, 0, getWidth(), getHeight());

                // Star dots
                g2.setColor(new Color(255, 255, 255, 60));
                int[][] dots = {{30,40},{80,80},{120,30},{200,60},{500,35},{600,80},
                    {680,45},{700,110},{50,200},{680,300},{720,400},{100,420}};
                for (int[] d : dots) {
                    g2.fillOval(d[0], d[1], 2, 2);
                }
            }
        };
        mainPanel.setOpaque(false);
        setContentPane(mainPanel);

        // --- TOP TITLE ---
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER)) {
            @Override protected void paintComponent(Graphics g) { super.paintComponent(g); setOpaque(false); }
        };
        topPanel.setOpaque(false);
        topPanel.setBorder(BorderFactory.createEmptyBorder(18, 20, 5, 20));

        JLabel titleLbl = new JLabel("— " + planetName.toUpperCase() + " —");
        titleLbl.setFont(new Font("Arial", Font.BOLD, 24));
        titleLbl.setForeground(planetColor.brighter());
        topPanel.add(titleLbl);
        mainPanel.add(topPanel, BorderLayout.NORTH);

        // --- CENTER: planet visual + info ---
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 20, 0)) {
            @Override protected void paintComponent(Graphics g) { super.paintComponent(g); setOpaque(false); }
        };
        centerPanel.setOpaque(false);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        // Left: animated planet visual
        JPanel planetVisual = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                setOpaque(false);

                int cx = getWidth() / 2;
                int cy = getHeight() / 2;
                int r = 85;

                // Glow
                RadialGradientPaint glow = new RadialGradientPaint(
                    new Point(cx, cy), r + 30,
                    new float[]{0f, 1f},
                    new Color[]{new Color(planetColor.getRed(), planetColor.getGreen(), planetColor.getBlue(), 60),
                                new Color(0, 0, 0, 0)}
                );
                g2.setPaint(glow);
                g2.fillOval(cx - r - 30, cy - r - 30, (r + 30) * 2, (r + 30) * 2);

                // Planet body gradient
                RadialGradientPaint planet = new RadialGradientPaint(
                    new Point(cx - 20, cy - 20), r * 2,
                    new float[]{0f, 0.5f, 1f},
                    new Color[]{planetColor.brighter(), planetColor, planetColor.darker().darker()}
                );
                g2.setPaint(planet);
                g2.fillOval(cx - r, cy - r, r * 2, r * 2);

                // Satürn ring
                if (planetName.equals("Satürn")) {
                    g2.setColor(new Color(200, 180, 120, 140));
                    g2.setStroke(new BasicStroke(10f));
                    g2.drawOval(cx - r - 35, cy - 18, (r + 35) * 2, 36);
                    g2.setColor(new Color(180, 160, 100, 90));
                    g2.setStroke(new BasicStroke(6f));
                    g2.drawOval(cx - r - 48, cy - 24, (r + 48) * 2, 48);
                }

                // Surface band lines (for gas giants)
                if (planetName.equals("Jüpiter") || planetName.equals("Satürn") ||
                    planetName.equals("Uranüs") || planetName.equals("Neptün")) {
                    g2.setClip(new java.awt.geom.Ellipse2D.Float(cx - r, cy - r, r * 2, r * 2));
                    g2.setStroke(new BasicStroke(4f));
                    for (int i = -3; i <= 3; i++) {
                        g2.setColor(new Color(255, 255, 255, 20));
                        g2.drawLine(cx - r, cy + i * 28, cx + r, cy + i * 28);
                    }
                    g2.setClip(null);
                }

                // Shine
                g2.setColor(new Color(255, 255, 255, 55));
                g2.fillOval(cx - r + 15, cy - r + 15, r / 2, r / 3);
            }
        };
        planetVisual.setOpaque(false);

        // Right: info panel
        JPanel infoPanel = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 12));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.setColor(new Color(planetColor.getRed(), planetColor.getGreen(), planetColor.getBlue(), 60));
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(1, 1, getWidth()-2, getHeight()-2, 20, 20);
            }
        };
        infoPanel.setOpaque(false);
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        String[] data = PLANET_DATA.getOrDefault(planetName, new String[]{"?","?","?","?","?","Bilgi yok."});
        String[][] infoRows = {
            {"📏", "Güneş'e Uzaklık", data[0]},
            {"🔁", "Yörünge Süresi", data[1]},
            {"🌡", "Ortalama Sıcaklık", data[2]},
            {"⭕", "Çap", data[3]},
            {"🛰", "Uydu Sayısı", data[4]},
        };

        for (String[] row : infoRows) {
            JPanel rowPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
            rowPanel.setOpaque(false);
            rowPanel.setMaximumSize(new Dimension(400, 32));

            JLabel iconLbl = new JLabel(row[0] + "  ");
            iconLbl.setFont(new Font("Arial", Font.PLAIN, 15));
            iconLbl.setForeground(new Color(180, 200, 255));

            JLabel keyLbl = new JLabel(row[1] + ": ");
            keyLbl.setFont(new Font("Arial", Font.BOLD, 13));
            keyLbl.setForeground(new Color(180, 200, 255));

            JLabel valLbl = new JLabel(row[2]);
            valLbl.setFont(new Font("Arial", Font.PLAIN, 13));
            valLbl.setForeground(Color.WHITE);

            rowPanel.add(iconLbl);
            rowPanel.add(keyLbl);
            rowPanel.add(valLbl);
            infoPanel.add(rowPanel);
            infoPanel.add(Box.createVerticalStrut(5));
        }

        // Separator
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(planetColor.getRed(), planetColor.getGreen(), planetColor.getBlue(), 100));
        sep.setMaximumSize(new Dimension(400, 2));
        infoPanel.add(Box.createVerticalStrut(8));
        infoPanel.add(sep);
        infoPanel.add(Box.createVerticalStrut(8));

        // Description
        JLabel descTitle = new JLabel("📝  Hakkında");
        descTitle.setFont(new Font("Arial", Font.BOLD, 13));
        descTitle.setForeground(new Color(180, 200, 255));
        descTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        infoPanel.add(descTitle);
        infoPanel.add(Box.createVerticalStrut(6));

        JTextArea descArea = new JTextArea(data[5]);
        descArea.setFont(new Font("Arial", Font.PLAIN, 12));
        descArea.setForeground(new Color(210, 220, 255));
        descArea.setOpaque(false);
        descArea.setEditable(false);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        descArea.setMaximumSize(new Dimension(400, 80));
        infoPanel.add(descArea);

        centerPanel.add(planetVisual);
        centerPanel.add(infoPanel);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // --- BOTTOM: back button ---
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER)) {
            @Override protected void paintComponent(Graphics g) { super.paintComponent(g); setOpaque(false); }
        };
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 20, 18, 20));

        JButton backBtn = new JButton("◀   Ana Menüye Dön") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(50, 50, 130),
                        0, getHeight(), new Color(30, 30, 90));
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.setColor(new Color(100, 120, 255));
                g2.setStroke(new BasicStroke(1.2f));
                g2.drawRoundRect(1, 1, getWidth()-2, getHeight()-2, 14, 14);
                super.paintComponent(g);
            }
        };
        backBtn.setFont(new Font("Arial", Font.BOLD, 13));
        backBtn.setForeground(Color.WHITE);
        backBtn.setContentAreaFilled(false);
        backBtn.setBorderPainted(false);
        backBtn.setFocusPainted(false);
        backBtn.setPreferredSize(new Dimension(200, 40));
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(e -> {
            parentFrame.setVisible(true);
            dispose();
        });

        bottomPanel.add(backBtn);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        // Planet rotation animation (repaint for glow pulse)
        rotateTimer = new javax.swing.Timer(50, e -> {
            rotateAngle += 0.5f;
            planetVisual.repaint();
        });
        rotateTimer.start();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                parentFrame.setVisible(true);
                dispose();
            }
        });
    }
}
