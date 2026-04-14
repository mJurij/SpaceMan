package demo;

import java.awt.Color;
import java.awt.event.KeyEvent;
import javax.swing.ImageIcon;
import javax.swing.Timer;

public class Okno2 extends javax.swing.JFrame {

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

    int alienX = 600;       // Začne izven zaslona na desni
    int alienY = 0;         // Višina (bomo nastavili glede na tla)
    int alienHitrost = 3;
    int alienSmer = -1;
    boolean knockedOut = false; //za characterja
    long knockoutCas = 0; // za characterja
    boolean alienMrtev = false;// za aliena
    long alienCas = 0;// za aliena
    int alienLives = 3;
    boolean alienPoskodovan = false;
    boolean alienUmira = false; // Ali trenutno kaže animacijo "smrti"
    long alienPoskodovanCas = 0;
    long alienMrtevCas = 0;

    int hitrostPadanja = 8;
    int playerSpeed = 10;
    long skokZacetekCas = 0;         // Kdaj se je skok začel
    boolean skokGifAktiven = false;

    int samoEnkrt = 0;

    boolean left, right;

    int score = 0, s = 0;

    boolean running = true;

    boolean paused = false;

    int maxOxygen = 150;
    int currentOxgyen = 150;

    ImageIcon characterLeft, characterRight, character, characterJump, characterInAir;
    ImageIcon bubbles2, kaplica, meteor, bubbles, bubbles3;
    ImageIcon alienStoji, alienLeft, alienRight, alienDeathLeft, alienDeathRight, alienHurtLeft, alienHurtRight;

    ImageIcon[] bubTab;
    ImageIcon[] metteor;

    public Okno2() {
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

        //alien
        alienStoji = new ImageIcon(getClass().getResource("/resources/monsterLeft.gif"));
        alienLeft = new ImageIcon(getClass().getResource("/resources/monsterLeft.gif"));
        alienRight = new ImageIcon(getClass().getResource("/resources/monsterRight.gif"));
        alienDeathLeft = new ImageIcon(getClass().getResource("/resources/monsterDeathLeft.gif"));
        alienDeathRight = new ImageIcon(getClass().getResource("/resources/monsterDeathRight.gif"));
        alienHurtLeft = new ImageIcon(getClass().getResource("/resources/monsterHurtLeft.gif"));
        alienHurtRight = new ImageIcon(getClass().getResource("/resources/monsterHurtRight.gif"));

        //tabela slik hrane
        ImageIcon[] slikeBubli = {bubbles, bubbles2, bubbles3, kaplica};
        ImageIcon[] meteori = {meteor};

        bubTab = slikeBubli;
        metteor = meteori;
        //jLabel character
        y = windowHeight - jLabel1.getIcon().getIconHeight();
        //katera hrana iz tabele hrana
        jLabel2.setIcon(bubTab[(int) (Math.random() * bubTab.length)]);
        jLabel6.setIcon(metteor[0]);

        //Jlabel2, pozicija na vrhu, na začetku
        oxygenX = (int) (Math.random() * windowWidth) - jLabel2.getIcon().getIconWidth();
        if (oxygenX < 0) {
            oxygenX = 0;
        }
        oxygenY = 0;

        meteorX = (int) (Math.random() * windowWidth) - jLabel6.getIcon().getIconWidth();
        if (meteorX < 0) {
            meteorX = 0;
        }
        meteorY = -300;

        jLabel2.setLocation(oxygenX, oxygenY);

        //Character
        ground = windowHeight - jLabel1.getIcon().getIconHeight()+6;
        y = ground;

        //Alien
        jLabelAlien.setIcon(alienStoji);
        alienX = windowWidth + 200; // Začne malo kasneje
        alienY = windowHeight - jLabelAlien.getIcon().getIconHeight(); 
        jLabelAlien.setLocation(alienX, alienY);

        //t1.start(); //začetek niti, timerja
        jLabel5.setVisible(false); //+score skrit
        jLabel3.setVisible(false);//resume button skrito

        //oxygen bar
        oxygenBar.setOpaque(true);
        oxygenBar.setBackground(Color.CYAN);
        oxygenBar.setBounds(0, 0, windowWidth, 20);
        jLabel8.setToolTipText(null);

        StiliranjeGumbov.poudariPolje(jLabel4);

        gameTimer = new javax.swing.Timer(20, e -> gameloop());
        gameTimer.start();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        oxygenBar = new javax.swing.JLabel();
        jLabelAlien = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();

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

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/caraLeft.gif"))); // NOI18N
        getContentPane().add(jLabel1);
        jLabel1.setBounds(160, 610, 60, 80);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/kaplica.gif"))); // NOI18N
        getContentPane().add(jLabel2);
        jLabel2.setBounds(30, 240, 50, 80);

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/pavza.png"))); // NOI18N
        jLabel3.setText("jLabel3");
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel3);
        jLabel3.setBounds(220, 350, 160, 170);

        jLabel4.setFont(new java.awt.Font("Press Start 2P", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 255, 204));
        jLabel4.setText("Točke: 0");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(40, 40, 220, 30);

        jLabel5.setForeground(new java.awt.Color(0, 255, 204));
        jLabel5.setText("jLabel5");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(400, 360, 50, 16);

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/meteorHiter.gif"))); // NOI18N
        jLabel6.setText("jLabel6");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(110, 240, 50, 90);
        getContentPane().add(oxygenBar);
        oxygenBar.setBounds(470, 40, 37, 0);

        jLabelAlien.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/monsterDeathLeft.gif"))); // NOI18N
        jLabelAlien.setText("jLabel7");
        getContentPane().add(jLabelAlien);
        jLabelAlien.setBounds(40, 610, 60, 80);

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/ozadjeLuna.png"))); // NOI18N
        jLabel8.setToolTipText("null");
        jLabel8.setMaximumSize(new java.awt.Dimension(600, 700));
        jLabel8.setMinimumSize(new java.awt.Dimension(600, 700));
        jLabel8.setPreferredSize(new java.awt.Dimension(600, 700));
        getContentPane().add(jLabel8);
        jLabel8.setBounds(0, 0, 600, 730);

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

        if (evt.getKeyCode() == KeyEvent.VK_SPACE) {

            if (!jumping && !knockedOut) {              // samo, če ni že v skoku
                jumping = true;
                skokGifAktiven = true;
                skokZacetekCas = System.currentTimeMillis();
                velocityY = jumpStrength; // poskok gor
            }
        }
        if (evt.getKeyCode() == KeyEvent.VK_UP) {

            if (!jumping && !knockedOut) {            
                jumping = true;
                skokGifAktiven = true;
                skokZacetekCas = System.currentTimeMillis();
                velocityY = jumpStrength; // poskok gor
            }
        }
        if (evt.getKeyCode() == KeyEvent.VK_P) {
            paused = !paused;
            jLabel3.setVisible(paused);
        }

        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            paused = false;
            jLabel3.setVisible(false);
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

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
        paused = false;
        jLabel3.setVisible(false);
    }//GEN-LAST:event_jLabel3MouseClicked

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
            java.util.logging.Logger.getLogger(Okno2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Okno2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Okno2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Okno2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {

            }
        });
    }

    private void showScorePopup(int points) {
        if (points >= 0) {
            jLabel5.setText("+" + points);      // npr. "+10"
            jLabel5.setLocation(x, y - 20);     // nad karakterjem
            jLabel5.setVisible(true);
        } else {
            jLabel5.setText("" + points);      // npr. "+10"
            jLabel5.setLocation(x, y - 20);     // nad karakterjem
            jLabel5.setVisible(true);
        }

        // nova nit, ki čaka 1 sekundo in potem skrije JLabel
        new javax.swing.Timer(1000, e -> jLabel5.setVisible(false)) {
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
        }
        if (score >= 40 && samoEnkrt == 1) {
            hitrostPadanja = hitrostPadanja + 2;
            samoEnkrt++;
        }
        if (score >= 60) {
            running = false;
            new zmaga().setVisible(true);
            dispose();
        }

        if (paused) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
            }

        }

        if (right == true && !knockedOut) {

            if (jLabel1.getX() + jLabel1.getWidth() <= windowWidth) {
                x += playerSpeed;//premik v desno
            }

            jLabel1.setIcon(characterRight);//slika levo
        }

        if (left == true && !knockedOut) {
            if (jLabel1.getX() >= 0) {
                x -= playerSpeed;//premik v levo
            }
            jLabel1.setIcon(characterLeft);//slika levo
        }

        if (left == false && right == false) {
            jLabel1.setIcon(character);//character gleda naprej
        }
        if (jumping) {
            if (skokGifAktiven && (System.currentTimeMillis() - skokZacetekCas < 500)) {
                skokGifAktiven = false;
                jLabel1.setIcon(characterJump);
            } else {
                jLabel1.setIcon(characterInAir);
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

        jLabel1.setLocation(x, y);//premik characterja
        //bubbles/kaplica
        if (oxygenY < windowHeight) {//znotraj okna
            oxygenY = oxygenY + hitrostPadanja;
            jLabel2.setLocation(oxygenX, oxygenY);
        } else {
            jLabel2.setIcon(bubTab[(int) (Math.random() * bubTab.length)]);
            do {
                oxygenX = (int) (Math.random() * windowWidth) - jLabel2.getIcon().getIconWidth();
                if (oxygenX < 0) {
                    oxygenX = 0;
                }
            } while (Math.abs(oxygenX - meteorX) < jLabel6.getWidth());
            oxygenY = 0;
            jLabel2.setLocation(oxygenX, oxygenY);
        }

        //meteor
        if (meteorY < windowHeight) {//znotraj okna
            meteorY = meteorY + hitrostPadanja;
            jLabel6.setLocation(meteorX, meteorY);
        } else {
            jLabel6.setIcon(metteor[0]);
            do {
                meteorX = (int) (Math.random() * windowWidth) - jLabel6.getIcon().getIconWidth();
                if (meteorX < 0) {
                    meteorX = 0;
                }
            } while (Math.abs(meteorX - oxygenX) < jLabel2.getWidth());
            meteorY = 0;
            jLabel6.setLocation(meteorX, meteorY);
        }

        if (jLabel2.getBounds().intersects(jLabel1.getBounds())) {
            if (jLabel2.getIcon() == bubbles2) {
                currentOxgyen = currentOxgyen + 12;
                updateOxygenBar();
            }
            if (jLabel2.getIcon() == bubbles3) {
                currentOxgyen = currentOxgyen + 12;
                updateOxygenBar();
            }
            if (jLabel2.getIcon() == bubbles) {
                currentOxgyen = currentOxgyen + 12;
                updateOxygenBar();
            }
            if (jLabel2.getIcon() == kaplica) {
                score = score + 10;
                showScorePopup(10);
                jLabel4.setText("Točke: " + score + "");
            }
            jLabel2.setIcon(bubTab[(int) (Math.random() * bubTab.length)]); //nova slika hrane

            oxygenX = (int) (Math.random() * windowWidth) - jLabel2.getIcon().getIconWidth();
            if (oxygenX < 0) {
                oxygenX = 0;
            }
            oxygenY = -300;
            jLabel2.setLocation(oxygenX, oxygenY); //nova pozicija  hrane na vrhu
        }
        if (jLabel6.getBounds().intersects(jLabel1.getBounds())) {

            if (jLabel6.getIcon() == meteor) {

                currentOxgyen -= 20;
                updateOxygenBar();

                if (currentOxgyen <= 0) {
                    running = false;
                    new konec().setVisible(true);
                    dispose();
                }
            }
            jLabel6.setIcon(metteor[0]); //nova slika hrane

            meteorX = (int) (Math.random() * windowWidth) - jLabel2.getIcon().getIconWidth();
            if (meteorX < 0) {
                meteorX = 0;
            }
            meteorY = 0;
            jLabel6.setLocation(meteorX, meteorY); //nova pozicija  hrane na vrhu
        }

        //Alien
        if (!paused) {
            if (alienUmira) {
                if (System.currentTimeMillis() - alienMrtevCas > 2500) {
                    alienUmira = false;
                    alienLives = 3;
                    jLabelAlien.setIcon(alienLeft);
                    alienX = windowWidth + 500; // Pošljemo ga izven ekrana
                    jLabelAlien.setLocation(alienX, alienY);
                }
            } else if (alienPoskodovan) {
                if (System.currentTimeMillis() - alienPoskodovanCas > 2000) {
                    alienPoskodovan = false;
                    if (alienSmer == -1) {
                        jLabelAlien.setIcon(alienLeft);
                    } else {
                        jLabelAlien.setIcon(alienRight);
                    }
                }
            } else {
                
                alienX = alienX + alienHitrost * alienSmer;
                if (alienX + jLabelAlien.getWidth() >= windowWidth) {
                    alienSmer = -1;
                    jLabelAlien.setIcon(alienLeft);
                }
                if (alienX <= 0) {
                    alienSmer = 1;
                    jLabelAlien.setIcon(alienRight);
                }
                jLabelAlien.setLocation(alienX, alienY);
            }

            if (jLabelAlien.getBounds().intersects(jLabel1.getBounds())) {

                if (!alienUmira) {

                    boolean padelNanj = (velocityY > 0) && (y + jLabel1.getHeight() < alienY + 30);

                    if (padelNanj && !alienPoskodovan) {
                        alienLives--;
                        velocityY = -10;

                        if (alienLives > 0) {
                            alienPoskodovan = true;
                            alienPoskodovanCas = System.currentTimeMillis();
                            if (alienSmer == -1) {
                                jLabelAlien.setIcon(alienHurtLeft);
                            }
                            if (alienSmer == 1) {
                                jLabelAlien.setIcon(alienHurtRight);
                            }

                        } else {
                            alienUmira = true;
                            alienMrtevCas = System.currentTimeMillis();
                            if (alienSmer == -1) {
                                jLabelAlien.setIcon(alienDeathLeft);
                            } else {
                                jLabelAlien.setIcon(alienDeathRight);
                            }
                        }
                    } else if (!alienPoskodovan && !knockedOut) {

                        currentOxgyen -= 30;
                        updateOxygenBar();

                        if (currentOxgyen <= 0) {
                            running = false;
                            new konec().setVisible(true);
                            dispose();
                        }

                        knockedOut = true;
                        knockoutCas = System.currentTimeMillis();
                        left = false;
                        right = false;
                    }
                }
            }

            if (knockedOut) {
                if (System.currentTimeMillis() - knockoutCas >= 1000) {
                    knockedOut = false;
                }
            }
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

            //t1.sleep(20);//v spanje, nastavitev hitrosti                    
        }

    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabelAlien;
    private javax.swing.JLabel oxygenBar;
    // End of variables declaration//GEN-END:variables
}


