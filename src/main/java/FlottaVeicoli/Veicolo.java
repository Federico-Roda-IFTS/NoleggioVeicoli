package FlottaVeicoli;
/*
Esercizio Avanzato
Scenario
Gestisci una flotta di veicoli in un’agenzia di noleggio. Ogni veicolo ha caratteristiche comuni, ma alcune proprietà e comportamenti dipendono dal tipo specifico (auto, moto, camion…).
Istruzioni
Classe base Veicolo:
Attributi comuni: marca (String), modello (String), prezzoGiornaliero (double)
Metodo dettagli() che stampa informazioni di base.
Metodo astratto calcolaCosto(int giorni) che calcola il costo del noleggio in base al numero di giorni.
Classi derivate:
Auto
Attributo aggiuntivo: numeroPorte (int)
Il costo giornaliero aumenta del 10% se ha più di 4 porte.
Moto
Attributo aggiuntivo: cilindrata (int)
Il costo giornaliero aumenta del 5% se la cilindrata è superiore a 500cc.
Camion
Attributo aggiuntivo: capacitaCarico (int, in tonnellate)
Il costo giornaliero aumenta del 20% se la capacità supera le 3 tonnellate.
Interfaccia Rifornibile:
Metodo rifornisci() che stampa un messaggio diverso a seconda del veicolo (es. “Rifornimento benzina per Auto”, “Rifornimento gasolio per Camion”).
Classe principale Main:
Creare un array o lista di Veicolo contenente almeno 2 Auto, 2 Moto e 1 Camion.
Stampare i dettagli di ogni veicolo usando polimorfismo.
Calcolare e stampare il costo del noleggio per un certo numero di giorni (ad esempio 5 giorni).
Chiamare il metodo rifornisci() per ogni veicolo che implementa Rifornibile.
Obiettivi dell’esercizio
Ereditarietà: tutte le classi derivate ereditano dalla classe base Veicolo.
Polimorfismo: il metodo dettagli() e calcolaCosto() hanno comportamenti diversi a seconda del tipo reale dell’oggetto.
Interfacce: tutti i veicoli che possono essere riforniti implementano Rifornibile.
Override e logica condizionale: il costo del noleggio varia a seconda degli attributi specifici.
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Veicolo {
    String brand;
    String model;
    double dailyPrice;

    public Veicolo(String brand, String model, double dailyPrice) {
        this.brand = brand;
        this.model = model;
        this.dailyPrice = dailyPrice;
    }

    public double getDailyPrice() {
        return dailyPrice;
    }

    public String details() {
        return "Veicolo: " + brand + " " + model;
    }
    public double cost(int giorni) {
        return (dailyPrice * giorni);
    }

    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Inserire la durata in giorni del noleggio: ");
        int giorni = scanner.nextInt();
        List<Veicolo> lista = new ArrayList<>();
        lista.add(new Auto("Audi", "A3", 100, 5));
        lista.add(new Auto("Fiat", "500", 80, 3));
        lista.add(new Moto("Ducati", "Panigale V4", 150, 1000));
        lista.add(new Moto("Yamaha", "Mt-03", 75, 349));
        lista.add(new Camion("Iveco", "Stralis", 200, 20));
        for (Veicolo v : lista) {
            System.out.println(v.details());
            if (v instanceof Rifornibile) {
                ((Rifornibile) v).Rifornisci();
            }
            System.out.printf("Il prezzo per il noleggio di %d giorni è: %.2f €\n", giorni, v.cost(giorni));
        }
    }
}
