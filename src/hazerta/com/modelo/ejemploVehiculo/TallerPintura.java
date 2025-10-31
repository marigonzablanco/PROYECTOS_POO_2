package hazerta.com.modelo.ejemploVehiculo;

public class TallerPintura implements Taller{
    private String nombre;

    @Override
    public String reparar(Coche coche) {
        return "Reparacion en taller Pintura: " + coche.toString();
    }

    public TallerPintura() {
    }

    @Override
    public String toString() {
        return "TallerPintura";
    }
}
