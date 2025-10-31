package hazerta.com.modelo.ejemploAbstracta;

import java.time.LocalDate;

public class Gerente extends Empleado{
    private double bono;
    private String responsabilidad;
    private boolean derechoCoche;
    private int numEmpleados;


    @Override
    public double calcularNomina() {
        return sueldo + bono*0.85;
    }

    public Gerente() {
    }

    public Gerente(String dni, String nombre, LocalDate fechaNacimiento, LocalDate fechaIngreso, double sueldo, double bono, String responsabilidad, boolean derechoCoche, int numEmpleados) {
        super(dni, nombre, fechaNacimiento, fechaIngreso, sueldo);
        this.bono = bono;
        this.responsabilidad = responsabilidad;
        this.derechoCoche = derechoCoche;
        this.numEmpleados = numEmpleados;
    }

    public double getBono() {
        return bono;
    }

    public void setBono(double bono) {
        this.bono = bono;
    }

    public String getResponsabilidad() {
        return responsabilidad;
    }

    public void setResponsabilidad(String responsabilidad) {
        this.responsabilidad = responsabilidad;
    }

    public boolean isDerechoCoche() {
        return derechoCoche;
    }

    public void setDerechoCoche(boolean derechoCoche) {
        this.derechoCoche = derechoCoche;
    }

    public int getNumEmpleados() {
        return numEmpleados;
    }

    public void setNumEmpleados(int numEmpleados) {
        this.numEmpleados = numEmpleados;
    }
}
