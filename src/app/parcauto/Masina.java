package app.parcauto;

import java.util.ArrayList;
import java.util.List;

public class Masina {

    public String producator;
    public String model;
    public int anFabricatie;
    public int pretInchiriere;
    public boolean disponibila;
    public List<String> clienti = new ArrayList<>();
    public String caroserie;


    public String descriereMasina() {
        String m = "";
        m += "Producator: " + producator + "\n";
        m += "Model: " + model + "\n";
        m += "An fabricatie: " + anFabricatie + "\n";
        m += "Pret inchiriere: " + pretInchiriere + " €/zi\n";
        m += "Disponibila: " + disponibila + "\n";
        m +="Caroserie: " + caroserie + "\n";
        m += "Clienti: ";
        for (String c : clienti) {
            m += c + " ";
        }
        return m;

    }
}
