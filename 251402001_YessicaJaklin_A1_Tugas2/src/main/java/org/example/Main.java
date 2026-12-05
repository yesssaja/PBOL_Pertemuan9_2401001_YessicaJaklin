package org.example;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.plaf.IconUIResource;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.InputStream;
import javax.imageio.ImageIO;

public class Main extends JFrame {

    private static final int UKURAN_GAMBAR = 190;
    private static final Color WARNA_AKSEN = new Color(30, 100, 200);
    private static final Color WARNA_AKSEN_HOVER = new Color(22, 82, 168);
    private static final Color WARNA_AKSEN_TEKAN = new Color(18, 66, 138);
    private static final Color WARNA_BORDER_KARTU = new Color(220, 224, 230);
    private static final Color WARNA_HOVER_KARTU = new Color(245, 249, 255);
    private static final Color WARNA_TEKS = new Color(33, 37, 41);

    private JPanel panelUtama;
    private PopupHewan popupMenu;

    public Main() {
        setTitle("Galeri Hewan");
        setSize(760, 405);
        setMinimumSize(new Dimension(720, 385));
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);
        setIconImage(buatIkonAplikasi());

        JMenuBar menuBar = new JMenuBar();

        JMenu menuFile = new JMenu("File");
        JMenu menuBantuan = new JMenu("Bantuan");

        JMenuItem itemSapaSemua = new JMenuItem("Sapa Semua Hewan");
        JMenuItem itemKeluar = new JMenuItem("Keluar");
        JMenuItem itemCaraInteraksi = new JMenuItem("Cara Interaksi");

        menuFile.add(itemSapaSemua);
        menuFile.addSeparator();
        menuFile.add(itemKeluar);
        menuBantuan.add(itemCaraInteraksi);

        menuBar.add(menuFile);
        menuBar.add(menuBantuan);

        this.setJMenuBar(menuBar);

        itemSapaSemua.addActionListener(e -> tampilkanSapaSemuaMenu());
        itemKeluar.addActionListener(e -> konfirmasiKeluar());
        itemCaraInteraksi.addActionListener(e -> tampilkanPetunjuk());

        popupMenu = new PopupHewan(this);

        panelUtama = new JPanel(new GridLayout(1, 3, 20, 0));
        panelUtama.setBackground(Color.WHITE);
        panelUtama.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        pasangMenuKlikKanan(panelUtama);

        panelUtama.add(buatKartuHewan(
                "Anjing",
                "anjing.png",
                "Guk Guk",
                "Halo! Aku anjing yang ceria, ayo bermain bersama!"
        ));
        panelUtama.add(buatKartuHewan(
                "Kucing",
                "kucing.png",
                "Meow Meow",
                "Halo! Aku kucing yang manis, tolong elus kepalaku!",
                0.35,
                0.5
        ));
        panelUtama.add(buatKartuHewan(
                "Ubur-ubur",
                "ubur.png",
                "Bluub Blubb",
                "Halo! Aku ubur-ubur kecil yang imut, senang bertemu denganmu!"
        ));

        this.add(panelUtama, BorderLayout.CENTER);

        JButton tombolSapa = buatTombolUtama("Sapa Mereka!");
        tombolSapa.addActionListener(e -> {
            String pesanSapa = "Halo teman-teman kecil!\n"
                    + "Anjing: Guk Guk!\n"
                    + "Kucing: Meow Meow!\n"
                    + "Ubur-ubur: Bluub Blubb!";
            JOptionPane.showMessageDialog(
                    this,
                    pesanSapa,
                    "Sapaan Terkirim",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        this.add(tombolSapa, BorderLayout.SOUTH);

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                konfirmasiKeluar();
            }
        });
    }

    private JPanel buatKartuHewan(String namaHewan, String namaFile, String suara, String sapaan) {
        return buatKartuHewan(namaHewan, namaFile, suara, sapaan, 0.5, 0.5);
    }

    private JPanel buatKartuHewan(String namaHewan, String namaFile, String suara, String sapaan,
                                  double fokusX, double fokusY) {
        Border borderNormal = BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(WARNA_BORDER_KARTU, 1),
                BorderFactory.createEmptyBorder(10, 10, 12, 10)
        );
        Border borderHover = BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(WARNA_AKSEN, 2),
                BorderFactory.createEmptyBorder(9, 9, 11, 9)
        );

        JPanel kartu = new JPanel();
        kartu.setLayout(new BoxLayout(kartu, BoxLayout.Y_AXIS));
        kartu.setBackground(Color.WHITE);
        kartu.setBorder(borderNormal);

        JLabel labelGambar = new JLabel("", SwingConstants.CENTER);
        labelGambar.setAlignmentX(Component.CENTER_ALIGNMENT);
        labelGambar.setPreferredSize(new Dimension(UKURAN_GAMBAR, UKURAN_GAMBAR));
        labelGambar.setMaximumSize(new Dimension(UKURAN_GAMBAR, UKURAN_GAMBAR));
        labelGambar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        labelGambar.setToolTipText("Klik untuk menyapa " + namaHewan);

        ImageIcon ikonGambar = muatGambar(namaFile, UKURAN_GAMBAR, UKURAN_GAMBAR, fokusX, fokusY);
        if (ikonGambar != null) {
            labelGambar.setIcon(ikonGambar);
        } else {
            tampilkanTeksPengganti(labelGambar, namaFile);
        }

        JLabel labelSuara = new JLabel(suara, SwingConstants.CENTER);
        labelSuara.setAlignmentX(Component.CENTER_ALIGNMENT);
        labelSuara.setFont(new Font("SansSerif", Font.BOLD, 14));
        labelSuara.setForeground(WARNA_TEKS);

        labelGambar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                labelSuara.setText(suara + "!");
                labelSuara.setForeground(WARNA_AKSEN);
                kartu.setBorder(borderHover);
                kartu.setBackground(WARNA_HOVER_KARTU);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                labelSuara.setText(suara);
                labelSuara.setForeground(WARNA_TEKS);
                kartu.setBorder(borderNormal);
                kartu.setBackground(Color.WHITE);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e)) {
                    JOptionPane.showMessageDialog(
                            Main.this,
                            namaHewan + " berkata: \"" + sapaan + "\"",
                            "Sapa " + namaHewan,
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (SwingUtilities.isRightMouseButton(e)) {
                    popupMenu.show(labelGambar, e.getX(), e.getY());
                }
            }
        });

        kartu.add(labelGambar);
        kartu.add(Box.createVerticalStrut(12));
        kartu.add(labelSuara);

        JPanel pembungkus = new JPanel(new GridBagLayout());
        pembungkus.setBackground(Color.WHITE);
        pembungkus.add(kartu);

        pasangMenuKlikKanan(kartu);
        pasangMenuKlikKanan(pembungkus);

        return pembungkus;
    }

    private void pasangMenuKlikKanan(JComponent komponen) {
        komponen.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseReleased(MouseEvent e) {
                if (SwingUtilities.isRightMouseButton(e)) {
                    popupMenu.show(komponen, e.getX(), e.getY());
                }
            }
        });
    }

    private JButton buatTombolUtama(String teks) {
        JButton tombol = new JButton(teks) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isPressed()) {
                    g2d.setColor(WARNA_AKSEN_TEKAN);
                } else if (getModel().isRollover()) {
                    g2d.setColor(WARNA_AKSEN_HOVER);
                } else {
                    g2d.setColor(WARNA_AKSEN);
                }
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        tombol.setFont(new Font("SansSerif", Font.BOLD, 13));
        tombol.setForeground(Color.WHITE);
        tombol.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        tombol.setFocusPainted(false);
        tombol.setBorderPainted(false);
        tombol.setContentAreaFilled(false);
        tombol.setOpaque(false);
        tombol.setRolloverEnabled(true);
        tombol.setPreferredSize(new Dimension(0, 40));
        return tombol;
    }

    private ImageIcon muatGambar(String namaFile, int lebarTarget, int tinggiTarget) {
        return muatGambar(namaFile, lebarTarget, tinggiTarget, 0.5, 0.5);
    }

    private ImageIcon muatGambar(String namaFile, int lebarTarget, int tinggiTarget,
                                 double fokusX, double fokusY) {
        BufferedImage imgAsli = null;
        try {
            try (InputStream is = Main.class.getResourceAsStream("/" + namaFile)) {
                if (is != null) {
                    imgAsli = ImageIO.read(is);
                }
            }
            if (imgAsli == null) {
                try (InputStream is = Main.class.getResourceAsStream(namaFile)) {
                    if (is != null) {
                        imgAsli = ImageIO.read(is);
                    }
                }
            }
            if (imgAsli == null) {
                String[] kandidatPath = {
                        namaFile,
                        "src/main/resources/" + namaFile,
                        "src/main/java/org/example/" + namaFile,
                        "Tugas2/src/main/java/org/example/" + namaFile
                };
                for (String path : kandidatPath) {
                    File file = new File(path);
                    if (file.exists()) {
                        imgAsli = ImageIO.read(file);
                        if (imgAsli != null) {
                            break;
                        }
                    }
                }
            }
            if (imgAsli == null) {
                return null;
            }

            int lebarAsli = imgAsli.getWidth();
            int tinggiAsli = imgAsli.getHeight();
            double rasioAsli = (double) lebarAsli / tinggiAsli;
            double rasioTarget = (double) lebarTarget / tinggiTarget;

            int cropX = 0;
            int cropY = 0;
            int cropLebar = lebarAsli;
            int cropTinggi = tinggiAsli;

            if (rasioAsli > rasioTarget) {
                cropLebar = (int) Math.round(tinggiAsli * rasioTarget);
                cropX = (int) Math.round((lebarAsli - cropLebar) * fokusX);
            } else if (rasioAsli < rasioTarget) {
                cropTinggi = (int) Math.round(lebarAsli / rasioTarget);
                cropY = (int) Math.round((tinggiAsli - cropTinggi) * fokusY);
            }

            cropX = Math.max(0, Math.min(cropX, lebarAsli - cropLebar));
            cropY = Math.max(0, Math.min(cropY, tinggiAsli - cropTinggi));

            BufferedImage imgPotong = imgAsli.getSubimage(cropX, cropY, cropLebar, cropTinggi);
            BufferedImage imgSkala = skalaBertahap(imgPotong, lebarTarget, tinggiTarget);

            return new ImageIcon(imgSkala);
        } catch (Exception ex) {
            return null;
        }
    }

    private BufferedImage skalaBertahap(BufferedImage sumber, int lebarTarget, int tinggiTarget) {
        BufferedImage saatIni = sumber;
        int lebar = sumber.getWidth();
        int tinggi = sumber.getHeight();

        while (lebar > lebarTarget * 2 || tinggi > tinggiTarget * 2) {
            lebar = Math.max(lebarTarget, lebar / 2);
            tinggi = Math.max(tinggiTarget, tinggi / 2);
            BufferedImage sementara = new BufferedImage(lebar, tinggi, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = sementara.createGraphics();
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g2d.drawImage(saatIni, 0, 0, lebar, tinggi, null);
            g2d.dispose();
            saatIni = sementara;
        }

        BufferedImage hasil = new BufferedImage(lebarTarget, tinggiTarget, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = hasil.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.drawImage(saatIni, 0, 0, lebarTarget, tinggiTarget, null);
        g2d.dispose();
        return hasil;
    }

    private void tampilkanTeksPengganti(JLabel labelGambar, String namaFile) {
        labelGambar.setOpaque(true);
        labelGambar.setBackground(new Color(220, 220, 220));
        labelGambar.setForeground(Color.DARK_GRAY);
        labelGambar.setText("[" + namaFile + " tidak ditemukan]");
    }

    public void tampilkanSapaSemuaMenu() {
        JOptionPane.showMessageDialog(
                this,
                "Semua hewan senang disapa olehmu!",
                "Message",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public void tampilkanPetunjuk() {
        String pesanPetunjuk = "• Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n"
                + "• Klik gambar hewan untuk menyapa masing-masing hewan.\n"
                + "• Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.";
        JOptionPane.showMessageDialog(
                this,
                pesanPetunjuk,
                "Petunjuk",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public void konfirmasiKeluar() {
        int pilihan = JOptionPane.showConfirmDialog(
                this,
                "Kamu yakin gamau sapa mereka :(",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        if (pilihan == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    private Image buatIkonAplikasi() {
        BufferedImage ikon = new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = ikon.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(new Color(30, 100, 200));
        g2d.fillRoundRect(2, 2, 28, 28, 8, 8);
        g2d.setColor(Color.WHITE);
        g2d.fillOval(10, 15, 12, 10);
        g2d.fillOval(7, 10, 4, 5);
        g2d.fillOval(12, 7, 4, 5);
        g2d.fillOval(17, 7, 4, 5);
        g2d.fillOval(21, 10, 4, 5);
        g2d.dispose();
        return ikon;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            Font menuFont = UIManager.getFont("MenuItem.font");
            Icon ikonKosong = new IconUIResource(new Icon() {
                @Override
                public void paintIcon(Component c, Graphics g, int x, int y) {
                }

                @Override
                public int getIconWidth() {
                    return 0;
                }

                @Override
                public int getIconHeight() {
                    return 0;
                }
            });
            UIManager.put("MenuItemUI", "javax.swing.plaf.basic.BasicMenuItemUI");
            UIManager.put("MenuItem.checkIcon", ikonKosong);
            UIManager.put("MenuItem.minimumTextOffset", 0);
            UIManager.put("MenuItem.afterCheckIconGap", 0);
            UIManager.put("MenuItem.checkIconOffset", 0);
            if (menuFont != null) {
                UIManager.put("MenuItem.font", menuFont);
            }
            UIManager.put("MenuItem.margin", new Insets(4, 10, 4, 14));
            UIManager.put("MenuItem.background", Color.WHITE);
            UIManager.put("MenuItem.foreground", Color.BLACK);
            UIManager.put("MenuItem.selectionBackground", new Color(235, 235, 235));
            UIManager.put("MenuItem.selectionForeground", Color.BLACK);
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}