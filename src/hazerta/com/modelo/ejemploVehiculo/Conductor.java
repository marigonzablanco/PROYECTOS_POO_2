package hazerta.com.modelo.ejemploVehiculo;

public class Conductor {
    private Vehiculo vehiculo;

    public Conductor() {
    }

    public Conductor(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public void conducir(){
        System.out.println("Estamos conduciendo el vehiculo: "+ vehiculo.toString());
    }
}
