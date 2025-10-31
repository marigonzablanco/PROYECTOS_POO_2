package hazerta.com.presentacion.ejemploEstaticas;

import hazerta.com.modelo.ejemploEstaticas.Contador;

public class ProbrarClaseEstatica {
    public static void main(String[] args) {
        System.out.println("Numero de Contadores: "+Contador.getContadorGlobal());
        Contador contador = new Contador();
        System.out.println("Numero de Contadores: "+Contador.getContadorGlobal());
        System.out.println(contador.toString());
        Contador contador1 = new Contador();
        System.out.println("Numero de Contadores: "+Contador.getContadorGlobal());
        System.out.println("Contador1: "+contador1.toString());
    }
}
