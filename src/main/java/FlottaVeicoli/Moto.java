package FlottaVeicoli;

public class Moto extends Veicolo implements Rifornibile {
    int cc;

    public Moto(String brand, String model, double dailyPrice, int cc) {
        super(brand, model, dailyPrice);
        this.cc = cc;
    }

    @Override
    public String details() {
        return super.details() + " - Cilindrata: " + cc + "cc";
    }

    @Override
    public double cost(int giorni) {
        double EffectiveDailyCost = dailyPrice;
        if (cc > 500) {
            EffectiveDailyCost = EffectiveDailyCost * 1.05;
        }
        return (EffectiveDailyCost * giorni);
    }

    @Override
    public void Rifornisci() {
        System.out.println("Rifornimento a Benzina");
    }
}
