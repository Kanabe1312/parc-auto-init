package app.parcauto;

import java.util.ArrayList;
import java.util.List;

public class MasinaService {

    public List<Masina> masinaList;

    public void loadMasini() {

        masinaList = new ArrayList<>();

        Masina m1 = new Masina();
        m1.producator = "BMW";
        m1.model = "M3";
        m1.anFabricatie = 2020;
        m1.pretInchiriere = 120;
        m1.disponibila = true;
        m1.caroserie = "coupe";

        Masina m2 = new Masina();
        m2.producator = "Audi";
        m2.model = "A4";
        m2.anFabricatie = 2019;
        m2.pretInchiriere = 80;
        m2.disponibila = false;
        m2.caroserie = "sedan";

        Masina m3 = new Masina();
        m3.producator = "Mercedes";
        m3.model = "C-Class";
        m3.anFabricatie = 2018;
        m3.pretInchiriere = 100;
        m3.disponibila = true;
        m3.caroserie = "suv";

        Masina m4 = new Masina();
        m4.producator = "Dacia";
        m4.model = "Duster";
        m4.anFabricatie = 2023;
        m4.pretInchiriere = 55;
        m4.disponibila = true;
        m4.caroserie = "oras";

        Masina m5 = new Masina();
        m5.producator = "Tesla";
        m5.model = "Model 3";
        m5.anFabricatie = 2022;
        m5.pretInchiriere = 150;
        m5.disponibila = false;
        m5.caroserie = "suv";

        masinaList.add(m1);
        masinaList.add(m2);
        masinaList.add(m3);
        masinaList.add(m4);
        masinaList.add(m5);
    }



    public void afisareMasini() {
        System.out.println("=== Lista Masini ===");

        for (int i = 0; i < masinaList.size(); i++) {
            Masina m = masinaList.get(i);
            System.out.println(m.descriereMasina());
            System.out.println("------------");
        }
    }


    public Masina getMasinaByModel(String model) {

        for (int i = 0; i < masinaList.size(); i++) {
            Masina m = masinaList.get(i);

            if (m.model.equalsIgnoreCase(model)) {
                return m;
            }
        }

        return null;
    }

    public void afisareMasiniDisponibile() {
        System.out.println("=== Masini disponibile ===");

        for (int i = 0; i < masinaList.size(); i++) {
            Masina m = masinaList.get(i);

            if (m.disponibila) {
                System.out.println(m.descriereMasina());
                System.out.println("------------");
            }
        }
    }

    public void afisareMasinidupaCaroserie() {
        System.out.println("=== Caroserie de Masina ===");
    }
}
