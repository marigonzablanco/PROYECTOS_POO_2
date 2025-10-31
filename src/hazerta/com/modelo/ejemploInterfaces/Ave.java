package hazerta.com.modelo.ejemploInterfaces;

public class Ave extends Animal implements ObjetoVolador{
    @Override
    public String volar() {
        return "El ave vuela";
    }

    @Override
    public String despegar() {
        return "El ave despega";
    }

    @Override
    public String aterrizar() {
        return "El ave aterriza";
    }
}
