package sarana1ls;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;

public class SalonGUI extends JFrame {

    private Salon salon = new Salon("sarana1ls");
    private Klijent klijent;

    private CardLayout cardLayout;
    private JPanel glavniPanel;

    private JTextField imePolje;
    private JTextField prezimePolje;
    private JTextField telefonPolje;

    private JComboBox<Usluga> uslugaLista;
    private JButton datumDugme;
    private LocalDate izabraniDatum = LocalDate.now();
    private JComboBox<LocalTime> vremeLista;

    private JLabel potvrdaTekst;

    private final Color roze = new Color(190, 132, 148);
    private final Color svetloRoze = new Color(250, 239, 243);
    private final Color tamnoRoze = new Color(139, 79, 99);
    private final Color bela = Color.WHITE;
    private final Color ivory = new Color(255, 251, 252);

    public SalonGUI() {

        setTitle("sarana1ls - Studio za nokte");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        glavniPanel = new JPanel(cardLayout);
        glavniPanel.setBackground(svetloRoze);

        glavniPanel.add(pocetnaStrana(), "pocetna");
        glavniPanel.add(prijavaStrana(), "prijava");
        glavniPanel.add(zakazivanjeStrana(), "zakazivanje");
        glavniPanel.add(potvrdaStrana(), "potvrda");

        add(glavniPanel);
        cardLayout.show(glavniPanel, "pocetna");
    }

    private JLabel naslov(String tekst, int velicina) {

        JLabel labela = new JLabel(tekst);
        labela.setFont(new Font("Serif", Font.BOLD, velicina));
        labela.setForeground(tamnoRoze);
        labela.setAlignmentX(Component.CENTER_ALIGNMENT);

        return labela;
    }

    private JButton dugme(String tekst) {

        JButton dugme = new JButton(tekst);

        dugme.setFont(new Font("Arial", Font.BOLD, 14));
        dugme.setForeground(bela);
        dugme.setBackground(roze);
        dugme.setFocusPainted(false);
        dugme.setBorder(BorderFactory.createEmptyBorder(12, 22, 12, 22));
        dugme.setCursor(new Cursor(Cursor.HAND_CURSOR));
        dugme.setPreferredSize(new Dimension(250, 46));
        dugme.setMaximumSize(new Dimension(250, 46));
        dugme.setOpaque(true);

        dugme.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                dugme.setBackground(tamnoRoze);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                dugme.setBackground(roze);
            }
        });

        return dugme;
    }

    private JPanel kartica() {

        JPanel panel = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(bela);

                g2.fillRoundRect(
                        0, 0,
                        getWidth(),
                        getHeight(),
                        28, 28
                );

                g2.dispose();
            }
        };

        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(35, 50, 35, 50));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        return panel;
    }

    private JLabel oznaka(String tekst) {

        JLabel labela = new JLabel(tekst);

        labela.setFont(new Font("Arial", Font.BOLD, 14));
        labela.setForeground(tamnoRoze);

        return labela;
    }

    private JTextField polje() {

        JTextField polje = new JTextField();

        polje.setFont(new Font("Arial", Font.PLAIN, 15));
        polje.setForeground(tamnoRoze);
        polje.setBackground(ivory);
        polje.setCaretColor(roze);

        polje.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(235, 211, 219), 1, true
                ),
                new EmptyBorder(8, 12, 8, 12)
        ));

        polje.setMaximumSize(new Dimension(330, 40));
        polje.setPreferredSize(new Dimension(330, 40));

        return polje;
    }

    private void stilizujListu(JComboBox<?> lista) {

        lista.setFont(new Font("Arial", Font.PLAIN, 14));
        lista.setForeground(tamnoRoze);
        lista.setBackground(ivory);

        lista.setBorder(BorderFactory.createLineBorder(
                new Color(235, 211, 219), 1, true
        ));

        lista.setMaximumSize(new Dimension(330, 40));
    }

    private void razmak(JPanel panel, int visina) {
        panel.add(Box.createVerticalStrut(visina));
    }

    private JPanel pocetnaStrana() {

        JPanel pozadina = new JPanel(new GridBagLayout());
        pozadina.setBackground(svetloRoze);

        JPanel sadrzaj = kartica();

        razmak(sadrzaj, 15);

        sadrzaj.add(naslov("sarana1ls", 48));

        razmak(sadrzaj, 5);

        sadrzaj.add(naslov("STUDIO ZA NOKTE", 15));

        razmak(sadrzaj, 30);

        sadrzaj.add(naslov("Dobro došli!", 28));

        razmak(sadrzaj, 10);

        JLabel opis = new JLabel(
                "Vaša lepota počinje malim detaljima."
        );

        opis.setFont(new Font("Arial", Font.PLAIN, 14));
        opis.setForeground(tamnoRoze);
        opis.setAlignmentX(Component.CENTER_ALIGNMENT);

        sadrzaj.add(opis);

        razmak(sadrzaj, 40);

        JButton prijava = dugme("PRIJAVI SE");

        prijava.addActionListener(e ->
                cardLayout.show(glavniPanel, "prijava")
        );

        sadrzaj.add(prijava);

        pozadina.add(sadrzaj);

        return pozadina;
    }

    private JPanel prijavaStrana() {

        JPanel pozadina = new JPanel(new GridBagLayout());
        pozadina.setBackground(svetloRoze);

        JPanel sadrzaj = kartica();

        sadrzaj.add(naslov("Prijava klijenta", 30));

        razmak(sadrzaj, 25);

        sadrzaj.add(oznaka("Ime:"));

        razmak(sadrzaj, 5);

        imePolje = polje();
        sadrzaj.add(imePolje);

        razmak(sadrzaj, 15);

        sadrzaj.add(oznaka("Prezime:"));

        razmak(sadrzaj, 5);

        prezimePolje = polje();
        sadrzaj.add(prezimePolje);

        razmak(sadrzaj, 15);

        sadrzaj.add(oznaka("Broj telefona:"));

        razmak(sadrzaj, 5);

        telefonPolje = polje();
        sadrzaj.add(telefonPolje);

        razmak(sadrzaj, 30);

        JButton nastavi = dugme("NASTAVI");

        nastavi.addActionListener(e -> {

            try {

                klijent = new Klijent(
                        imePolje.getText(),
                        prezimePolje.getText(),
                        telefonPolje.getText()
                );

                cardLayout.show(glavniPanel, "zakazivanje");
                refreshTimes();

            } catch (IllegalArgumentException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage(),
                        "Greška",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        });

        sadrzaj.add(nastavi);

        razmak(sadrzaj, 10);

        JButton nazad = new JButton("Nazad");

        nazad.setForeground(tamnoRoze);
        nazad.setBackground(bela);
        nazad.setFocusPainted(false);
        nazad.setBorderPainted(false);
        nazad.setCursor(new Cursor(Cursor.HAND_CURSOR));
        nazad.setAlignmentX(Component.CENTER_ALIGNMENT);

        nazad.addActionListener(e ->
                cardLayout.show(glavniPanel, "pocetna")
        );

        sadrzaj.add(nazad);

        pozadina.add(sadrzaj);

        return pozadina;
    }

    private JPanel zakazivanjeStrana() {

        JPanel pozadina = new JPanel(new GridBagLayout());
        pozadina.setBackground(svetloRoze);

        JPanel sadrzaj = kartica();

        sadrzaj.add(naslov("Zakažite svoj termin", 30));

        razmak(sadrzaj, 25);

        sadrzaj.add(oznaka("Izaberite uslugu:"));

        razmak(sadrzaj, 5);

        uslugaLista = new JComboBox<>(
                salon.getUsluge().toArray(new Usluga[0])
        );

        stilizujListu(uslugaLista);

        sadrzaj.add(uslugaLista);

        razmak(sadrzaj, 20);

        sadrzaj.add(oznaka("Izaberite datum:"));

        razmak(sadrzaj, 5);

        datumDugme = new JButton(
                izabraniDatum.format(
                        DateTimeFormatter.ofPattern("dd.MM.yyyy")
                )
        );

        datumDugme.setFont(new Font("Arial", Font.PLAIN, 15));
        datumDugme.setForeground(tamnoRoze);
        datumDugme.setBackground(ivory);
        datumDugme.setFocusPainted(false);
        datumDugme.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(235, 211, 219), 1, true
                ),
                new EmptyBorder(8, 12, 8, 12)
        ));

        datumDugme.setMaximumSize(new Dimension(330, 40));
        datumDugme.setPreferredSize(new Dimension(330, 40));
        datumDugme.setAlignmentX(Component.CENTER_ALIGNMENT);

        datumDugme.addActionListener(e -> otvoriKalendar());

        sadrzaj.add(datumDugme);

        razmak(sadrzaj, 20);

        sadrzaj.add(oznaka("Slobodni termini:"));

        razmak(sadrzaj, 5);

        vremeLista = new JComboBox<>();

        stilizujListu(vremeLista);

        sadrzaj.add(vremeLista);

        razmak(sadrzaj, 10);

        JLabel radnoVreme = new JLabel(
                "Radno vreme salona: 09:00 - 18:00"
        );

        radnoVreme.setFont(new Font("Arial", Font.ITALIC, 12));
        radnoVreme.setForeground(tamnoRoze);
        radnoVreme.setAlignmentX(Component.CENTER_ALIGNMENT);

        sadrzaj.add(radnoVreme);

        razmak(sadrzaj, 25);

        JButton potvrdi = dugme("POTVRDI TERMIN");

        potvrdi.addActionListener(e ->
                potvrdiZakazivanje()
        );

        sadrzaj.add(potvrdi);

        razmak(sadrzaj, 10);

        JButton nazad = new JButton("Nazad");

        nazad.setForeground(tamnoRoze);
        nazad.setBackground(bela);
        nazad.setFocusPainted(false);
        nazad.setBorderPainted(false);
        nazad.setCursor(new Cursor(Cursor.HAND_CURSOR));
        nazad.setAlignmentX(Component.CENTER_ALIGNMENT);

        nazad.addActionListener(e ->
                cardLayout.show(glavniPanel, "prijava")
        );

        sadrzaj.add(nazad);

        uslugaLista.addActionListener(e -> refreshTimes());

        pozadina.add(sadrzaj);

        return pozadina;
    }


    private void otvoriKalendar() {

        JDialog prozor = new JDialog(
                this,
                "Izaberite datum",
                true
        );

        prozor.setSize(470, 430);
        prozor.setLocationRelativeTo(this);
        prozor.setResizable(false);

        JPanel glavni = new JPanel(new BorderLayout(10, 15));
        glavni.setBackground(bela);
        glavni.setBorder(new EmptyBorder(15, 15, 15, 15));

        YearMonth[] mesec = {
                YearMonth.from(izabraniDatum)
        };

        JPanel zaglavlje = new JPanel(new BorderLayout(10, 0));
        zaglavlje.setBackground(bela);

        JButton prethodni = new JButton("<");
        JButton sledeci = new JButton(">");

        JLabel nazivMeseca = new JLabel("", JLabel.CENTER);
        nazivMeseca.setFont(new Font("Arial", Font.BOLD, 19));
        nazivMeseca.setForeground(tamnoRoze);

        prethodni.setFont(new Font("Arial", Font.BOLD, 18));
        sledeci.setFont(new Font("Arial", Font.BOLD, 18));

        prethodni.setForeground(tamnoRoze);
        sledeci.setForeground(tamnoRoze);

        prethodni.setBackground(svetloRoze);
        sledeci.setBackground(svetloRoze);

        prethodni.setFocusPainted(false);
        sledeci.setFocusPainted(false);

        prethodni.setBorder(
                BorderFactory.createEmptyBorder(6, 14, 6, 14)
        );

        sledeci.setBorder(
                BorderFactory.createEmptyBorder(6, 14, 6, 14)
        );

        zaglavlje.add(prethodni, BorderLayout.WEST);
        zaglavlje.add(nazivMeseca, BorderLayout.CENTER);
        zaglavlje.add(sledeci, BorderLayout.EAST);

        JPanel dani = new JPanel(new GridLayout(7, 7, 5, 5));
        dani.setBackground(bela);

        String[] daniUNedelji = {
                "P", "U", "S", "Č", "P", "S", "N"
        };

        Runnable osvezi = () -> {

            nazivMeseca.setText(
                    mesec[0].getMonth().getDisplayName(
                            TextStyle.FULL,
                            new Locale("sr", "RS")
                    ) + " " + mesec[0].getYear()
            );

            dani.removeAll();

            for (String naziv : daniUNedelji) {

                JLabel oznakaDana = new JLabel(
                        naziv,
                        JLabel.CENTER
                );

                oznakaDana.setForeground(tamnoRoze);
                oznakaDana.setFont(
                        new Font("Arial", Font.BOLD, 15)
                );

                dani.add(oznakaDana);
            }

            int prviDan = mesec[0]
                    .atDay(1)
                    .getDayOfWeek()
                    .getValue();

            for (int i = 1; i < prviDan; i++) {
                dani.add(new JLabel(""));
            }

            for (int i = 1; i <= mesec[0].lengthOfMonth(); i++) {

                LocalDate datum = mesec[0].atDay(i);

                JButton dan = new JButton(String.valueOf(i));

                dan.setFont(new Font("Arial", Font.PLAIN, 15));
                dan.setMargin(new Insets(2, 2, 2, 2));
                dan.setFocusPainted(false);

                dan.setBorder(BorderFactory.createLineBorder(
                        new Color(245, 225, 232), 1, true
                ));

                dan.setPreferredSize(new Dimension(48, 42));

                if (datum.isBefore(LocalDate.now())) {

                    dan.setEnabled(false);
                    dan.setBackground(new Color(235, 235, 235));
                    dan.setForeground(Color.GRAY);

                } else {

                    dan.setBackground(
                            datum.equals(izabraniDatum)
                                    ? roze
                                    : svetloRoze
                    );

                    dan.setForeground(
                            datum.equals(izabraniDatum)
                                    ? bela
                                    : tamnoRoze
                    );

                    dan.addActionListener(e -> {

                        izabraniDatum = datum;

                        datumDugme.setText(
                                datum.format(
                                        DateTimeFormatter.ofPattern(
                                                "dd.MM.yyyy"
                                        )
                                )
                        );

                        prozor.dispose();
                        refreshTimes();
                    });
                }

                dani.add(dan);
            }

            while (dani.getComponentCount() < 49) {
                dani.add(new JLabel(""));
            }

            dani.revalidate();
            dani.repaint();
        };

        prethodni.addActionListener(e -> {

            if (mesec[0].isAfter(
                    YearMonth.from(LocalDate.now())
            )) {

                mesec[0] = mesec[0].minusMonths(1);
                osvezi.run();
            }
        });

        sledeci.addActionListener(e -> {

            mesec[0] = mesec[0].plusMonths(1);
            osvezi.run();
        });

        osvezi.run();

        glavni.add(zaglavlje, BorderLayout.NORTH);
        glavni.add(dani, BorderLayout.CENTER);

        prozor.add(glavni);
        prozor.setVisible(true);
    }

    private void refreshTimes() {

        if (vremeLista == null ||
                datumDugme == null ||
                uslugaLista == null) {

            return;
        }

        vremeLista.removeAllItems();

        LocalDate datum = izabraniDatum;

        Usluga usluga =
                (Usluga) uslugaLista.getSelectedItem();

        if (usluga == null) {
            return;
        }

        LocalTime[] ponudjeniTermini = {
                LocalTime.of(9, 0),
                LocalTime.of(11, 0),
                LocalTime.of(13, 0),
                LocalTime.of(15, 0)
        };

        for (LocalTime vreme : ponudjeniTermini) {

            if (salon.daLiJeTerminSlobodan(
                    datum, vreme, usluga
            )) {

                vremeLista.addItem(vreme);
            }
        }

        if (vremeLista.getItemCount() == 0) {

            vremeLista.setEnabled(false);
            vremeLista.addItem(null);

        } else {

            vremeLista.setEnabled(true);
        }
    }


    private void potvrdiZakazivanje() {

        if (vremeLista.getSelectedItem() == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Izaberite slobodan termin!",
                    "Obaveštenje",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        LocalDate datum = izabraniDatum;

        LocalTime vreme =
                (LocalTime) vremeLista.getSelectedItem();

        Usluga usluga =
                (Usluga) uslugaLista.getSelectedItem();

        try {

            salon.zakaziTermin(
                    klijent,
                    usluga,
                    datum,
                    vreme
            );

            String tekst =
                    "<html><div style='text-align:center;'>"
                    + "<h2>Termin je uspešno zakazan!</h2>"
                    + "<br>Klijent: " + klijent.getIme()
                    + " " + klijent.getPrezime()
                    + "<br>Telefon: " + klijent.getBrojTelefona()
                    + "<br>Usluga: " + usluga.getNaziv()
                    + "<br>Datum: " + datum
                    + "<br>Vreme: " + vreme
                    + "<br>Cena: " + usluga.getCena() + " RSD"
                    + "<br><br>Hvala na ukazanom poverenju!"
                    + "</div></html>";

            potvrdaTekst.setText(tekst);

            cardLayout.show(glavniPanel, "potvrda");

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Greška",
                    JOptionPane.WARNING_MESSAGE
            );

            refreshTimes();
        }
    }

    private JPanel potvrdaStrana() {

        JPanel pozadina = new JPanel(new GridBagLayout());
        pozadina.setBackground(svetloRoze);

        JPanel sadrzaj = kartica();

        sadrzaj.add(naslov("sarana1ls", 42));

        razmak(sadrzaj, 25);

        potvrdaTekst = naslov("", 17);

        sadrzaj.add(potvrdaTekst);

        razmak(sadrzaj, 35);

        JButton noviTermin = dugme("ZAKAŽI NOVI TERMIN");

        noviTermin.addActionListener(e -> {

            imePolje.setText("");
            prezimePolje.setText("");
            telefonPolje.setText("");

            cardLayout.show(glavniPanel, "pocetna");
        });

        sadrzaj.add(noviTermin);

        pozadina.add(sadrzaj);

        return pozadina;
    }
}