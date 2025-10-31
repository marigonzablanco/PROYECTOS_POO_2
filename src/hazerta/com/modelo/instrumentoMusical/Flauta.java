package hazerta.com.modelo.instrumentoMusical;

public class Flauta extends InstrumentoMusical{
    private String material;

    @Override
    public String emitirSonido() {
        return "Sonido de la flauta";
    }

    public Flauta() {
    }

    public Flauta(String marca, String material) {
        super(marca);
        this.material = material;
    }
}
