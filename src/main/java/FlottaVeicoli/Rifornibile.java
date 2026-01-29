package FlottaVeicoli;

public interface Rifornibile {
     default void Rifornisci() {
        System.out.println("Rifornimento Veicolo");
    }
}
