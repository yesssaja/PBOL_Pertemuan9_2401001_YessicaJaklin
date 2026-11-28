package org.example;

import javax.swing.*;

public class PopupHewan extends JPopupMenu {

    public PopupHewan(Main mainFrame) {
        JMenuItem popupSapa = new JMenuItem("Sapa Semua Hewan");
        JMenuItem popupPetunjuk = new JMenuItem("Cara Interaksi");
        JMenuItem popupKeluar = new JMenuItem("Keluar");

        add(popupSapa);
        add(popupPetunjuk);
        addSeparator();
        add(popupKeluar);

        popupSapa.addActionListener(e -> mainFrame.tampilkanSapaSemuaMenu());
        popupPetunjuk.addActionListener(e -> mainFrame.tampilkanPetunjuk());
        popupKeluar.addActionListener(e -> mainFrame.konfirmasiKeluar());
    }
}