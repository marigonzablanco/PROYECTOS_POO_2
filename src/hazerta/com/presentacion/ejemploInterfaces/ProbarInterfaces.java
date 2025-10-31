package hazerta.com.presentacion.ejemploInterfaces;

import hazerta.com.modelo.ejemploInterfaces.Ave;
import hazerta.com.modelo.ejemploInterfaces.Avion;
import hazerta.com.modelo.ejemploInterfaces.Hidroavion;
import hazerta.com.modelo.ejemploInterfaces.Superman;

public class ProbarInterfaces {
    public static void main(String[] args) {

        Avion a1 = new Avion();
        System.out.println(a1.despegar());
        System.out.println(a1.volar());
        System.out.println(a1.aterrizar());

        Ave a2 = new Ave();
        System.out.println(a2.despegar());
        System.out.println(a2.volar());
        System.out.println(a2.aterrizar());
        System.out.println(a2.comer());

        Superman a3 = new Superman();
        System.out.println(a3.despegar());
        System.out.println(a3.volar());
        System.out.println(a3.aterrizar());

        Hidroavion a4 = new Hidroavion();
        System.out.println(a4.despegar());
        System.out.println(a4.volar());
        System.out.println(a4.aterrizar());
        System.out.println(a4.atracar());
        System.out.println(a4.navegar());
    }
}
