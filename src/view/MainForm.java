package view;

import controllers.MainController;
import models.Order;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class MainForm extends JFrame {
    private JPanel MainPanel;
    private JLabel loadLabel;
    private JButton loadButton;
    private JTable orderTable;

    MainController mc = new MainController(this);

    String[] collumns = {
            "ID", "Datum", "Zákazník", "Produkt",
            "Kategorie", "Počet", "Cena/ks", "Stav"
    };
    DefaultTableModel modelTabulky = new DefaultTableModel(collumns, 0);

    // load button triggered
    public MainForm() {
        init();
        loadButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                mc.scanFile();
                mc.updateTable();
            }
        });
    }

    public void init() {
        setTitle("Le tit");
        setSize(new Dimension(400, 400));
        setContentPane(MainPanel);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        setResizable(false);

        /*
        String[] collumns = {
                "ID", "Datum", "Zákazník", "Produkt",
                "Kategorie", "Počet", "Cena/ks", "Stav"
        };
        DefaultTableModel modelTabulky = new DefaultTableModel(collumns, 0);
         */
        orderTable = new JTable(modelTabulky);

    }

    public void updateTable(List<Order> list) {
        //modelTabulky.setRowCount(0);
        for (Order o : list) {
            modelTabulky.addRow(new Object[]{o.getId(), o.getDatum(), o.getZakaznik(), o.getProdukt(), o.getKategorie(), o.getPocet(), o.getCenaZaKus(), o.getStav()});
        }
        System.out.println("table updated");
        System.out.println("row count: " + modelTabulky.getRowCount());
        mc.printList();
    }
}
