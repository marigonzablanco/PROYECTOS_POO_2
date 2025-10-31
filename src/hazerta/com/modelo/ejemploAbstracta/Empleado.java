package hazerta.com.modelo.ejemploAbstracta;

import java.time.LocalDate;

public abstract class Empleado {
    private String dni;
    private String nombre;
    private LocalDate fechaNacimiento;
    private LocalDate fechaIngreso;
    protected double sueldo;

    public Empleado() {
    }

    public Empleado(String dni, String nombre, LocalDate fechaNacimiento, LocalDate fechaIngreso, double sueldo) {
        this.dni = dni;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.fechaIngreso = fechaIngreso;
        this.sueldo = sueldo;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public abstract double calcularNomina();

}
