package org.example;

import javax.swing.*;
import javax.swing.plaf.IconUIResource;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.InputStream;
import javax.imageio.ImageIO;

public class Main extends JFrame {

    private JPanel panelUtama;
    private PopupHewan popupMenu;

    public Main() {
        setTitle("Galeri Hewan");
        setSize(750, 480);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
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

        panelUtama = new JPanel(new GridLayout(1, 3, 15, 0));
        panelUtama.setBackground(Color.WHITE);
        panelUtama.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panelUtama.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseReleased(MouseEvent e) {
                if (SwingUtilities.isRightMouseButton(e)) {
                    popupMenu.show(panelUtama, e.getX(), e.getY());
                }
            }
        });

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
                "Halo! Aku kucing yang manis, tolong elus kepalaku!"
        ));
        panelUtama.add(buatKartuHewan(
                "Ubur-ubur",
                "ubur.png",
                "Bluub Blubb",
                "Halo! Aku ubur-ubur kecil yang imut, senang bertemu denganmu!"
        ));

        this.add(panelUtama, BorderLayout.CENTER);

        JButton tombolSapa = new JButton("Sapa Mereka!");
        tombolSapa.setFont(new Font("SansSerif", Font.BOLD, 13));
        tombolSapa.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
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
        JPanel kartu = new JPanel(new BorderLayout(0, 10));
        kartu.setBackground(Color.WHITE);
        kartu.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JLabel labelGambar = new JLabel("", SwingConstants.CENTER);
        labelGambar.setPreferredSize(new Dimension(190, 190));
        labelGambar.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));
        labelGambar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        labelGambar.setToolTipText("Klik untuk menyapa " + namaHewan);

        ImageIcon ikonGambar = muatGambar(namaFile, 190, 190);
        if (ikonGambar != null) {
            labelGambar.setIcon(ikonGambar);
        } else {
            tampilkanTeksPengganti(labelGambar, namaFile);
        }

        JLabel labelSuara = new JLabel(suara, SwingConstants.CENTER);
        labelSuara.setFont(new Font("SansSerif", Font.BOLD, 14));
        labelSuara.setForeground(Color.BLACK);

        labelGambar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                labelSuara.setText(suara + "!");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                labelSuara.setText(suara);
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

        kartu.add(labelGambar, BorderLayout.CENTER);
        kartu.add(labelSuara, BorderLayout.SOUTH);

        return kartu;
    }

    private ImageIcon muatGambar(String namaFile, int lebarTarget, int tinggiTarget) {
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
                        "src/main/java/org/example/" + namaFile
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

            BufferedImage imgSkala = new BufferedImage(lebarTarget, tinggiTarget, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = imgSkala.createGraphics();
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.drawImage(imgAsli, 0, 0, lebarTarget, tinggiTarget, null);
            g2d.dispose();

            return new ImageIcon(imgSkala);
        } catch (Exception ex) {
            return null;
        }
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