package app.parcauto;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.Scanner;

public class ViewMasina {

    public MasinaService masinaService = new MasinaService();
    Scanner sc = new Scanner(System.in);

    public void meniu() {
        System.out.println("1 -> Afisare masini");
        System.out.println("2 -> Inchiriaza masina");
        System.out.println("3 -> Returneaza masina");
        System.out.println("4 -> Masini disponibile");
        System.out.println("5 -> Istoric client");
        System.out.println("6 -> Istoric inchirieri masina");
        System.out.println("7 -> Masina cea mai populara");
        System.out.println("8 -> Afisare masini dupa tip caroserie");
        System.out.println("9 -> Calculeaza pretul inchirierii");

    }

    public void play() {

        masinaService.loadMasini();

        while (true) {
            meniu();
            int alegere = Integer.parseInt(sc.nextLine());

            switch (alegere) {
                case 1: afisareMasini(); break;
                case 2: inchiriazaMasina(); break;
                case 3: returneazaMasina(); break;
                case 4: masiniDisponibile(); break;
                case 5: istoricClient(); break;
                case 6: istoricMasina(); break;
                case 7: masinaPopulara(); break;
                case 8:afisaredupaCaroserie(); break;
                case 9:calculPretInchiriere(); break;
                default: meniu();
            }
        }
    }

    public void afisareMasini() {
        masinaService.afisareMasini();
    }

    public void masiniDisponibile() {
        masinaService.afisareMasiniDisponibile();
    }

    public void inchiriazaMasina() {
        System.out.println("Introdu modelul masinii dorite:");
        String model = sc.nextLine();

        Masina m = masinaService.getMasinaByModel(model);

        if (m != null && m.disponibila) {
            System.out.println("Introdu numele tau:");
            String client = sc.nextLine();
            m.clienti.add(client);
            m.disponibila = false;

            System.out.println("Masina " + m.model + " a fost inchiriata!");
        } else {
            System.out.println("Masina nu este disponibila.");
        }
    }

    public void returneazaMasina() {
        System.out.println("Introdu modelul masinii pe care o returnezi:");
        String model = sc.nextLine();

        Masina m = masinaService.getMasinaByModel(model);

        if (m != null) {
            m.disponibila = true;
            System.out.println("Masina " + m.model + " a fost returnata. Multumim!");
        } else {
            System.out.println("Masina nu exista.");
        }
    }

    public void istoricClient() {
        System.out.println("Introdu numele clientului:");
        String nume = sc.nextLine();

        for (int i = 0; i < masinaService.masinaList.size(); i++) {
            Masina m = masinaService.masinaList.get(i);

            for (int j = 0; j < m.clienti.size(); j++) {
                if (m.clienti.get(j).equalsIgnoreCase(nume)) {
                    System.out.println("Clientul " + nume + " a închiriat: " + m.model);
                }
            }
        }
    }

    public void istoricMasina() {
        System.out.println("Introdu modelul masinii:");
        String model = sc.nextLine();

        Masina m = masinaService.getMasinaByModel(model);

        if (m != null) {
            System.out.print("Masina " + model + " a fost inchiriata de: ");
            for (int i = 0; i < m.clienti.size(); i++) {
                System.out.print(m.clienti.get(i) + " ");
            }
            System.out.println();
        } else {
            System.out.println("Masina nu exista.");
        }
    }

    public void masinaPopulara() {

        Masina populara = null;
        int max = -1;

        for (int i = 0; i < masinaService.masinaList.size(); i++) {
            Masina m = masinaService.masinaList.get(i);

            if (m.clienti.size() > max) {
                max = m.clienti.size();
                populara = m;
            }
        }

        if (populara != null) {
            System.out.println("Cea mai populara masina este: " + populara.model);
        } else {
            System.out.println("Nu exista masini in lista.");
        }
    }
    public void afisaredupaCaroserie() {
        System.out.println("Introduceti tip caroserie:");
        String car = sc.nextLine();
        boolean gasit = false;

        for (int i = 0; i < masinaService.masinaList.size(); i++) {
            Masina m = masinaService.masinaList.get(i);
            if (m.caroserie.equals(car)) {
                System.out.println(m.descriereMasina());
                System.out.println("------------");
                gasit = true;
            }
        }
        if (!gasit) {
            System.out.println("Tipul de caroserie nu exista.");
        }
    }

    public void calculPretInchiriere() {
        System.out.println("Introdu modelul masinii:");
        String model = sc.nextLine();

        Masina m = masinaService.getMasinaByModel(model);

        if (m == null) {
            System.out.println("Masina nu exista.");
            return;
        }

        System.out.println("Introdu numarul de zile pentru inchiriere:");
        int zile = Integer.parseInt(sc.nextLine());
        int total = m.pretInchiriere * zile;

        if (zile >= 30) {
            total = total - (total * 15 / 100);
        }
        if (total >= 60) {
            total = total - (total * 25 / 100);
        }
        if (total >= 100) {
            total = total - (total * 35 / 100);
        }



        System.out.println("-----------");
        System.out.println("Model: " + m.model);
        System.out.println("Pret/zi: " + m.pretInchiriere + " €");
        System.out.println("Zile: " + zile);
        System.out.println("Pret total: " + total + " €");
        System.out.println("-----------");
    }

}
