package models;

import java.time.LocalDate;

public class Order {

    private int id;
    private LocalDate datum;
    private String zakaznik;
    private String produkt;
    private String kategorie;
    private int pocet;
    private int cenaZaKus;
    private String stav;

    public Order(String input) {
        String[] splitter = input.split(",");
        this.id = Integer.parseInt(splitter[0]);
        this.datum = LocalDate.parse(splitter[1]);
        this.zakaznik = splitter[2];
        this.produkt = splitter[3];
        this.kategorie = splitter[4];
        this.pocet = Integer.parseInt(splitter[5]);
        this.cenaZaKus = Integer.parseInt(splitter[6]);
        this.stav = splitter[7];
    }
}
