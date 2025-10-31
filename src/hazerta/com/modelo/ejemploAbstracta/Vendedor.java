package hazerta.com.modelo.ejemploAbstracta;

import java.time.LocalDate;

public class Vendedor extends Empleado{
    private float comision;
    private double ventas;


    @Override
    public double calcularNomina() {
        return (comision* ventas + sueldo)* 0.85;
    }

    public Vendedor() {
    }

    public Vendedor(String dni, String nombre, LocalDate fechaNacimiento, LocalDate fechaIngreso, double sueldo, float comision, double ventas) {
        super(dni, nombre, fechaNacimiento, fechaIngreso, sueldo);
        this.comision = comision;
        this.ventas = ventas;
    }

    public float getComision() {
        return comision;
    }

    public void setComision(float comision) {
        this.comision = comision;
    }

    public double getVentas() {
        return ventas;
    }

    public void setVentas(double ventas) {
        this.ventas = ventas;
    }
}
