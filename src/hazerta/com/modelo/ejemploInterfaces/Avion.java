package hazerta.com.modelo.ejemploInterfaces;

public class Avion extends  Vehiculo implements ObjetoVolador{
    @Override
    public String volar() {
        return "El avion esta volando";
    }

    @Override
    public String despegar() {
        return "El avion esta despegando";
    }

    @Override
    public String aterrizar() {
        return "El avion esta aterrizando";
    }
}
