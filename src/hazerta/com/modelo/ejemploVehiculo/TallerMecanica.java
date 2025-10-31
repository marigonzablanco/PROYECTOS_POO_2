package hazerta.com.modelo.ejemploVehiculo;

public class TallerMecanica implements Taller{
    @Override
    public String reparar(Coche coche) {
        return "Reparación en taller Mecanica: " + coche.toString();
    }

    public TallerMecanica() {
    }

    @Override
    public String toString() {
        return "TallerMecanica{}";
    }
}
