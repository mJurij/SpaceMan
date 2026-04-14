package demo;

import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.border.Border;

public class StiliranjeGumbov {

    public static void VesoljskiStil(JButton gumb) {
        Color svetloModra = new Color(100, 180, 255);
        Color modriRob = new Color(180, 220, 255);

        java.awt.Font gumbFont = new java.awt.Font("Press Start 2P", java.awt.Font.BOLD, 12);
        gumb.setFont(gumbFont);
        Border padding = BorderFactory.createEmptyBorder(5, 10, 5, 10);
        Border spodnjiRob = BorderFactory.createMatteBorder(0, 0, 2, 0, svetloModra);
        Border privzetiBorder = BorderFactory.createCompoundBorder(spodnjiRob, padding);

        //odstrani osnovn videz gumba
        gumb.setOpaque(false);
        gumb.setContentAreaFilled(false);
        gumb.setBorderPainted(true);
        gumb.setForeground(Color.WHITE);
        gumb.setBorder(privzetiBorder);
        gumb.setFocusPainted(false);
        gumb.setUI(new javax.swing.plaf.basic.BasicButtonUI());//da se prikaze slikca

        //obravanje ko grem z misko cez
        gumb.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                gumb.setForeground(modriRob);
                gumb.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(modriRob, 1), padding));
                gumb.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                gumb.setForeground(Color.WHITE);
                gumb.setBorder(privzetiBorder);
            }
        });
    }

    public static void stilirajText(JTextField polje) {
        Color svetloModra = new Color(100, 180, 255);
        Color modriRob = new Color(180, 220, 255);

        polje.setBackground(new java.awt.Color(0, 0, 0, 0));
        polje.setOpaque(false);
        polje.setForeground(Color.WHITE);
        polje.setCaretColor(Color.WHITE);
        polje.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 14));

        //za robove da niso odrezani
        Border spodnjaCrta = BorderFactory.createMatteBorder(0, 0, 1, 0, svetloModra);
        Border zamikLevo = BorderFactory.createEmptyBorder(0, 10, 0, 0);
        Border privzetiBorder = BorderFactory.createCompoundBorder(spodnjaCrta, zamikLevo);

        polje.setBorder(privzetiBorder);

        polje.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                polje.setForeground(modriRob);
                polje.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(modriRob, 1), zamikLevo));
                polje.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                polje.setForeground(Color.WHITE);
                polje.setBorder(privzetiBorder);
            }
        });
    }

    public static void poudariPolje(JLabel nalepka) {
        Color modriRob = new Color(180, 220, 255);
        
        Border zamikLevo = BorderFactory.createEmptyBorder(0, 10, 0, 0);

        nalepka.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(modriRob, 1), zamikLevo));
    }
}
