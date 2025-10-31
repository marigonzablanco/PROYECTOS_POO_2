package hazerta.com.modelo.ejemploVehiculo;

public class SeguroCoche {
    private Taller taller;
    private String aseguradora;

    public String reparar(Coche coche){
        return "Coche con matricula: " + coche.getMatricula() +" y modelo: "
                + coche.getModelo()+ " esta en reparacion en el taller: " + taller.toString();
    }

    public SeguroCoche() {
    }

    public SeguroCoche(Taller taller, String aseguradora) {
        this.taller = taller;
        this.aseguradora = aseguradora;
    }
}
