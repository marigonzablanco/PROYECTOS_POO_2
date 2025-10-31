package hazerta.com.modelo.ejemploInforme;

public class Director implements Empleado{
    private InterfaceInforme informe;

    @Override
    public String getTareas() {
        return "El Director no tiene Tareas";
    }

    @Override
    public String getInforme() {
        return informe.verInforme();
    }

    public Director() {
    }

    public Director(InterfaceInforme informe) {
        this.informe = informe;
    }

    public void setInforme(InterfaceInforme informe) {
        this.informe = informe;
    }

    @Override
    public String toString() {
        return "Director{" +
                "informe=" + informe +
                '}';
    }
}
