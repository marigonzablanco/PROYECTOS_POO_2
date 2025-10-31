package hazerta.com.modelo.ejemploInterfaces;

public class Hidroavion extends Vehiculo implements Nautico, ObjetoVolador{

    @Override
    public String atracar() {
        return "El Hidroavion esta atracando";
    }

    @Override
    public String navegar() {
        return "El Hidroavion esta navegando";
    }

    @Override
    public String volar() {
        return "El Hidroavion esta volando";
    }

    @Override
    public String despegar() {
        return "El Hidroavion esta despegando";
    }

    @Override
    public String aterrizar() {
        return "El Hidroavion esta aterrizando";
    }
}
