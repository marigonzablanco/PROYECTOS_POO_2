package hazerta.com.modelo.ejemploInforme;

public class Secretario implements Empleado{
    private InterfaceInforme informe;

    @Override
    public String getTareas() {
        return "El secretario no tiene tareas";
    }

    @Override
    public String getInforme() {
        return informe.toString();
    }

    public Secretario() {
    }

    public Secretario(InterfaceInforme informe) {
        this.informe = informe;
    }

    public void setInforme(InterfaceInforme informe) {
        this.informe = informe;
    }

    @Override
    public String toString() {
        return "Secretario{" +
                "informe=" + informe +
                '}';
    }
}
