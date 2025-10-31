package hazerta.com.modelo.ejemploAbstracta;

import java.time.LocalDate;

public class Operador extends  Empleado{
    private int numPiezas;
    private double nomtoPiezas;

    @Override
    public double calcularNomina() {
        return (nomtoPiezas * numPiezas + sueldo)*0.85;
    }

    public Operador() {
    }

    public Operador(String dni, String nombre, LocalDate fechaNacimiento, LocalDate fechaIngreso, double sueldo, int numPiezas, double nomtoPiezas) {
        super(dni, nombre, fechaNacimiento, fechaIngreso, sueldo);
        this.numPiezas = numPiezas;
        this.nomtoPiezas = nomtoPiezas;
    }

    public int getNumPiezas() {
        return numPiezas;
    }

    public void setNumPiezas(int numPiezas) {
        this.numPiezas = numPiezas;
    }
}
