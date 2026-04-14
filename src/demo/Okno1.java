package demo;

import java.awt.Color;
import java.awt.event.KeyEvent;
import javax.swing.ImageIcon;
import javax.swing.Timer;

public class Okno1 extends javax.swing.JFrame {

    public static int windowWidth = 600;
    public static int windowHeight = 700;
    int ground = 0;
    boolean jumping = false;   // ali je v skoku
    int velocityY = 0;         // trenutna navpična hitrost
    int gravity = 1;           // sila gravitacije (pospešek navzdol)
    int jumpStrength = -15;    // začetna hitrost skoka navzgor

    long casBar = 0;

    Timer gameTimer;

    int x = 50;
    int y = 350;

    int oxygenX = 0, meteorX = 0;
    int oxygenY = 0, meteorY = 0;

    int hitrostPadanja = 8;
    int playerSpeed = 10;
    long skokZacetekCas = 0;
    boolean skokGifAktiven = false;

    int samoEnkrt = 0;

    boolean left, right;

    int score = 0;

    boolean running = true;

    boolean paused = false;

    int maxOxygen = 150;
    int currentOxgyen = 150;

    ImageIcon characterLeft, characterRight, character, characterJump, characterInAir;
    ImageIcon bubbles2, kaplica, meteor, bubbles, bubbles3;

    ImageIcon[] bubTab;
    ImageIcon[] metteor;

    public Okno1() {
        initComponents();

        //nalaganje slik
        characterLeft = new ImageIcon(getClass().getResource("/resources/caraLeft.gif"));
        characterRight = new ImageIcon(getClass().getResource("/resources/caraRight.gif"));
        character = new ImageIcon(getClass().getResource("/resources/caraStand.png"));
        characterJump = new ImageIcon(getClass().getResource("/resources/caraJump.gif"));
        characterInAir = new ImageIcon(getClass().getResource("/resources/caraAir.png"));

        bubbles2 = new ImageIcon(getClass().getResource("/resources/threebubles.png"));
        kaplica = new ImageIcon(getClass().getResource("/resources/kaplica.gif"));
        meteor = new ImageIcon(getClass().getResource("/resources/meteorHiter.gif"));
        bubbles = new ImageIcon(getClass().getResource("/resources/threebubles.png"));
        bubbles3 = new ImageIcon(getClass().getResource("/resources/threebubles.png"));
        //tabela slik hrane
        ImageIcon[] slikeBubli = {bubbles, bubbles2, bubbles3, kaplica};
        ImageIcon[] meteori = {meteor};

        bubTab = slikeBubli;
        metteor = meteori;
        //jLabel character
        y = windowHeight - jLabelKarakter.getIcon().getIconHeight();
        //katera hrana iz tabele hrana
        jLabelKisik.setIcon(bubTab[(int) (Math.random() * bubTab.length)]);
        jLabelMeteor.setIcon(metteor[0]);

        oxygenX = (int) (Math.random() * windowWidth) - jLabelKisik.getIcon().getIconWidth();
        if (oxygenX < 0) {
            oxygenX = 0;
        }
        oxygenY = 0;
        jLabelKisik.setLocation(oxygenX, oxygenY);

        meteorX = (int) (Math.random() * windowWidth) - jLabelMeteor.getIcon().getIconWidth();
        if (meteorX < 0) {
            meteorX = 0;
        }
        meteorY = -300;

        ground = windowHeight - jLabelKarakter.getIcon().getIconHeight() + 3;
        y = ground;
        //t1.start(); //začetek niti, timerja
        jLabelPopOut.setVisible(false); //+score skrit
        jLabelPavza.setVisible(false);//resume button skrito

        //oxygen bar
        oxygenBar.setOpaque(true);
        oxygenBar.setBackground(Color.CYAN);
        oxygenBar.setBounds(0, 0, windowWidth, 20);
        jLabelOzadje.setToolTipText(null);

        StiliranjeGumbov.poudariPolje(jLabelTocke);
        
        gameTimer = new javax.swing.Timer(20, e -> gameloop());
        gameTimer.start();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelKarakter = new javax.swing.JLabel();
        jLabelKisik = new javax.swing.JLabel();
        jLabelPavza = new javax.swing.JLabel();
        jLabelTocke = new javax.swing.JLabel();
        jLabelPopOut = new javax.swing.JLabel();
        jLabelMeteor = new javax.swing.JLabel();
        oxygenBar = new javax.swing.JLabel();
        jLabelOzadje = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(600, 700));
        setPreferredSize(new java.awt.Dimension(600, 700));
        setResizable(false);
        addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                formKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                formKeyReleased(evt);
            }
        });
        getContentPane().setLayout(null);

        jLabelKarakter.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/caraLeft.gif"))); // NOI18N
        getContentPane().add(jLabelKarakter);
        jLabelKarakter.setBounds(186, 540, 60, 87);

        jLabelKisik.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/kaplica.gif"))); // NOI18N
        getContentPane().add(jLabelKisik);
        jLabelKisik.setBounds(50, 220, 50, 80);

        jLabelPavza.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/pavza.png"))); // NOI18N
        jLabelPavza.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabelPavzaMouseClicked(evt);
            }
        });
        getContentPane().add(jLabelPavza);
        jLabelPavza.setBounds(220, 350, 160, 180);

        jLabelTocke.setFont(new java.awt.Font("Press Start 2P", 0, 18)); // NOI18N
        jLabelTocke.setForeground(new java.awt.Color(0, 255, 204));
        jLabelTocke.setText("Točke: 0");
        getContentPane().add(jLabelTocke);
        jLabelTocke.setBounds(40, 40, 190, 30);

        jLabelPopOut.setForeground(new java.awt.Color(0, 255, 204));
        jLabelPopOut.setText("jLabel5");
        getContentPane().add(jLabelPopOut);
        jLabelPopOut.setBounds(440, 220, 50, 16);

        jLabelMeteor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/meteorHiter.gif"))); // NOI18N
        jLabelMeteor.setText("jLabel6");
        getContentPane().add(jLabelMeteor);
        jLabelMeteor.setBounds(120, 210, 50, 90);
        getContentPane().add(oxygenBar);
        oxygenBar.setBounds(470, 40, 37, 0);

        jLabelOzadje.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/ozadjeLuna.png"))); // NOI18N
        jLabelOzadje.setToolTipText("null");
        jLabelOzadje.setMaximumSize(new java.awt.Dimension(600, 700));
        jLabelOzadje.setMinimumSize(new java.awt.Dimension(600, 700));
        jLabelOzadje.setPreferredSize(new java.awt.Dimension(600, 700));
        getContentPane().add(jLabelOzadje);
        jLabelOzadje.setBounds(0, 0, 600, 730);

        setSize(new java.awt.Dimension(614, 738));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_formKeyPressed

        if (evt.getKeyCode() == KeyEvent.VK_LEFT) {
            left = true;
        }

        if (evt.getKeyCode() == KeyEvent.VK_RIGHT) {
            right = true;
        }

        if (evt.getKeyCode() == KeyEvent.VK_UP || evt.getKeyCode() == KeyEvent.VK_SPACE) {

            if (!jumping) {
                jumping = true;
                skokGifAktiven = true;
                skokZacetekCas = System.currentTimeMillis();
                velocityY = jumpStrength; // poskok gor
            }
        }
        if (evt.getKeyCode() == KeyEvent.VK_P) {
            paused = !paused;
            jLabelPavza.setVisible(paused);
        }

        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            paused = false;
            jLabelPavza.setVisible(false);
        }


    }//GEN-LAST:event_formKeyPressed

    private void formKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_formKeyReleased

        if (evt.getKeyCode() == KeyEvent.VK_LEFT) {
            left = false;
        }

        if (evt.getKeyCode() == KeyEvent.VK_RIGHT) {
            right = false;
        }


    }//GEN-LAST:event_formKeyReleased

    private void jLabelPavzaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelPavzaMouseClicked
        paused = false;
        jLabelPavza.setVisible(false);
    }//GEN-LAST:event_jLabelPavzaMouseClicked

    public static void main(String args[]) {

        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Okno1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Okno1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Okno1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Okno1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {

            }
        });
    }

    private void showScorePopup(int points) {
        jLabelPopOut.setText("+" + points);
        jLabelPopOut.setLocation(x, y - 20);
        jLabelPopOut.setVisible(true);

        new javax.swing.Timer(1000, e -> jLabelPopOut.setVisible(false)) {
            {
                setRepeats(false);
                start();
            }
        };
    }

    

    private void updateOxygenBar() {
        int sirina = (int) (((double) currentOxgyen / maxOxygen) * windowWidth);
        oxygenBar.setBounds(0, 0, sirina, 20);

        if (currentOxgyen < 75 && currentOxgyen >= 25) {
            oxygenBar.setBackground(Color.ORANGE);
        } else if (currentOxgyen < 30) {
            oxygenBar.setBackground(Color.RED);
        } else {
            oxygenBar.setBackground(Color.CYAN);
        }
    }

    //razred timer, ki vsebuje metodo run
    private void gameloop() {
        if (!running) {
            gameTimer.stop();
            return;
        }

        if (paused) {
            return;
        }

        if (score >= 20 && samoEnkrt == 0) {
            hitrostPadanja = hitrostPadanja + 2;
            samoEnkrt++;
        }if (score >= 40 && samoEnkrt == 1) {
            hitrostPadanja = hitrostPadanja + 2;
            samoEnkrt++;
        }if (score >= 60) {
            meni.stopnja2 = 1;
            running = false;
            new Level2().setVisible(true);
            dispose();
        }

        if (paused) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
            }

        }

        if (right == true) {

            if (jLabelKarakter.getX() + jLabelKarakter.getWidth() <= windowWidth) {
                x += playerSpeed;//premik v desno
            }

            jLabelKarakter.setIcon(characterRight);//slika levo
        }

        if (left == true) {
            if (jLabelKarakter.getX() >= 0) {
                x -= playerSpeed;//premik v levo
            }
            jLabelKarakter.setIcon(characterLeft);//slika levo
        }

        if (left == false && right == false) {
            jLabelKarakter.setIcon(character);//character gleda naprej
        }
        if (jumping) {
            if (skokGifAktiven && (System.currentTimeMillis() - skokZacetekCas < 500)) {
                skokGifAktiven = false;
                jLabelKarakter.setIcon(characterJump);
            } else {
                jLabelKarakter.setIcon(characterInAir);
            }
            y = y + velocityY;
            velocityY = velocityY + gravity;

            // če doseže tla, se ustavi
            if (y >= ground) {
                y = ground;
                jumping = false;
                velocityY = 0;
            }
        }

        jLabelKarakter.setLocation(x, y);//premik characterja
        //bubbles/kaplica
        if (oxygenY < windowHeight) {//znotraj okna
            oxygenY = oxygenY + hitrostPadanja;
            jLabelKisik.setLocation(oxygenX, oxygenY);
        } else {
            jLabelKisik.setIcon(bubTab[(int) (Math.random() * bubTab.length)]);
            do {
                oxygenX = (int) (Math.random() * windowWidth) - jLabelKisik.getIcon().getIconWidth();
                if (oxygenX < 0) {
                    oxygenX = 0;
                }
            } while (Math.abs(oxygenX - meteorX) < jLabelMeteor.getWidth());
            oxygenY = 0;
            jLabelKisik.setLocation(oxygenX, oxygenY);
        }

        //meteor
        if (meteorY < windowHeight) {//znotraj okna
            meteorY = meteorY + hitrostPadanja;
            jLabelMeteor.setLocation(meteorX, meteorY);
        } else {
            jLabelMeteor.setIcon(metteor[0]);
            do {
                meteorX = (int) (Math.random() * windowWidth) - jLabelMeteor.getIcon().getIconWidth();
                if (meteorX < 0) {
                    meteorX = 0;
                }
            } while (Math.abs(meteorX - oxygenX) < jLabelKisik.getWidth());
            meteorY = 0;
            jLabelMeteor.setLocation(meteorX, meteorY);
        }

        if (jLabelKisik.getBounds().intersects(jLabelKarakter.getBounds())) {
            if (jLabelKisik.getIcon() == bubbles2) {
                currentOxgyen = currentOxgyen + 12;
                updateOxygenBar();
            }
            if (jLabelKisik.getIcon() == bubbles3) {
                currentOxgyen = currentOxgyen + 12;
                updateOxygenBar();
            }
            if (jLabelKisik.getIcon() == bubbles) {
                currentOxgyen = currentOxgyen + 12;
                updateOxygenBar();
            }
            if (jLabelKisik.getIcon() == kaplica) {
                score = score + 10;
                showScorePopup(10);
                jLabelTocke.setText("Točke: " + score + "");
            }
            jLabelKisik.setIcon(bubTab[(int) (Math.random() * bubTab.length)]);

            oxygenX = (int) (Math.random() * windowWidth) - jLabelKisik.getIcon().getIconWidth();
            if (oxygenX < 0) {
                oxygenX = 0;
            }
            oxygenY = -300;
            jLabelKisik.setLocation(oxygenX, oxygenY);
        }
        if (jLabelMeteor.getBounds().intersects(jLabelKarakter.getBounds())) {

            if (jLabelMeteor.getIcon() == meteor) {
                currentOxgyen -= 20;
                updateOxygenBar();

                if (currentOxgyen <= 0) {
                    running = false;
                    new konec().setVisible(true);
                    dispose();
                }
            }
            jLabelMeteor.setIcon(metteor[0]); 

            meteorX = (int) (Math.random() * windowWidth) - jLabelMeteor.getIcon().getIconWidth();
            if (meteorX < 0) {
                meteorX = 0;
            }
            meteorY = 0;
            jLabelMeteor.setLocation(meteorX, meteorY); 
        }

        if (System.currentTimeMillis() - casBar >= 1000) {
            currentOxgyen = currentOxgyen - 5;
            casBar = System.currentTimeMillis();
            updateOxygenBar();
            if (currentOxgyen <= 0) {
                running = false;
                new konec().setVisible(true);
                dispose();
            }                  
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabelKarakter;
    private javax.swing.JLabel jLabelKisik;
    private javax.swing.JLabel jLabelMeteor;
    private javax.swing.JLabel jLabelOzadje;
    private javax.swing.JLabel jLabelPavza;
    private javax.swing.JLabel jLabelPopOut;
    private javax.swing.JLabel jLabelTocke;
    private javax.swing.JLabel oxygenBar;
    // End of variables declaration//GEN-END:variables
}
