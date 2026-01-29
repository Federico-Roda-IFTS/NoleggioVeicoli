package FlottaVeicoli;

public class Auto extends Veicolo  {
    public int nPorte;

    public Auto(String brand, String model, double dailyPrice, int nPorte) {
        super(brand, model, dailyPrice);
        this.nPorte = nPorte;
    }

    @Override
    public String details() {
        return super.details() + " - " + nPorte + " Porte.";
    }

    @Override
    public double cost(int giorni) {
        double EffectiveDailyCost = getDailyPrice();
        if (nPorte > 4) {
            EffectiveDailyCost = (EffectiveDailyCost * 1.10);
        }
        return (EffectiveDailyCost * giorni);
    }

    /*@Override
    public void Rifornisci() {
        System.out.println("Rifornimento a Benzina");
    } */
}
