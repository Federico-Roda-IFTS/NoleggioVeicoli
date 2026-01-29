package FlottaVeicoli;

public class Camion extends Veicolo implements Rifornibile {
    double LoadCapacity;

    public Camion(String brand, String model, double dailyPrice, double loadCapacity) {
        super(brand, model, dailyPrice);
        LoadCapacity = loadCapacity;
    }

    @Override
    public String details() {
        return super.details() + " con capacità di carico di " + LoadCapacity + " tonnellate";
    }

    @Override
    public double cost(int giorni) {
        double EffectiveDailyCost = dailyPrice;
        if (LoadCapacity > 3) {
            EffectiveDailyCost = (EffectiveDailyCost * 1.20);
        }
        return (EffectiveDailyCost * giorni);
    }

    @Override
    public void Rifornisci() {
        System.out.println("Rifornimento a Gasolio");
    }
}
