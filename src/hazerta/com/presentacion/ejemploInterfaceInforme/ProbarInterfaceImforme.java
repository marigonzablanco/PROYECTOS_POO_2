package hazerta.com.presentacion.ejemploInterfaceInforme;

import hazerta.com.modelo.ejemploInforme.Director;
import hazerta.com.modelo.ejemploInforme.Empleado;
import hazerta.com.modelo.ejemploInforme.InformeTrimestre3;
import hazerta.com.modelo.ejemploInforme.InterfaceInforme;

public class ProbarInterfaceImforme {
    public static void main(String[] args) {
        Empleado empleado1 = new Director();
        Director director = (Director) empleado1;

        InterfaceInforme informe1 = new InformeTrimestre3();

        ((Director) empleado1).setInforme(informe1);

        System.out.println(empleado1.getInforme());
    }
}

