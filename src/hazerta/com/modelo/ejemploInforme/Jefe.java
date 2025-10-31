package hazerta.com.modelo.ejemploInforme;

public class Jefe implements Empleado{
    private InterfaceInforme informe;

    @Override
    public String getTareas() {
        return "El jefe no tiene tareas";
    }

    @Override
    public String getInforme() {
        return informe.verInforme();
    }

    public Jefe() {
    }

    public Jefe(InterfaceInforme informe) {
        this.informe = informe;
    }

    public void setInforme(InterfaceInforme informe) {
        this.informe = informe;
    }

    @Override
    public String toString() {
        return "Jefe{" +
                "informe=" + informe +
                '}';
    }
}
