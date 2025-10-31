package hazerta.com.modelo.ejemploVehiculo;

public class Coche implements Vehiculo{
    private int deposito;
    private String matricula;
    private String modelo;

    @Override
    public String moverse() {
        if(this.deposito >0){
            return "El coche se mueve";
        }else {
            return "No hay gasolina";
        }
    }

    public Coche() {
    }

    public Coche(int deposito) {
        this.deposito = deposito;
    }

    public Coche(int deposito, String matricula, String modelo) {
        this.deposito = deposito;
        this.matricula = matricula;
        this.modelo = modelo;
    }

    public int getDeposito() {
        return deposito;
    }

    public void setDeposito(int deposito) {
        this.deposito = deposito;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public String toString() {
        return "Coche{" +
                "deposito=" + deposito +
                ", matricula='" + matricula + '\'' +
                ", modelo='" + modelo + '\'' +
                '}';
    }
}