package hazerta.com.presentacion.ejemploException;

import hazerta.com.excepciones.ExcepcionPersonalizada;
import hazerta.com.excepciones.Fecha;

public class ProbarException {
    public static void main(String[] args) {
        Fecha f1 = new Fecha();
        try {
            f1.setMes(15);
        } catch (ExcepcionPersonalizada e) {
            System.out.println("Error: "+ e.getMessage());
        }
        System.out.println("Ultima linea");
    }
}
