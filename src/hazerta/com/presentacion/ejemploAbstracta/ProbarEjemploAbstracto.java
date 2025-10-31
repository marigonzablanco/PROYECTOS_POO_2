package hazerta.com.presentacion.ejemploAbstracta;

import hazerta.com.modelo.ejemploAbstracta.Gerente;
import hazerta.com.modelo.ejemploAbstracta.Operador;
import hazerta.com.modelo.ejemploAbstracta.Vendedor;

import java.time.LocalDate;

public class ProbarEjemploAbstracto {
    public static void main(String[] args) {

        Gerente gerente = new Gerente("1245781g", "Juan Perez" ,
                LocalDate.of(1992, 8, 30),
                LocalDate.of(2018, 12,3),
                3_500, 500,"ventas" ,true, 10 );
        System.out.println("calcular  nomina de Gerete: "+ gerente.calcularNomina());


        Vendedor vendedor = new Vendedor("12455689P", "Luis Boffil",
                LocalDate.of(1987,9,30),
                LocalDate.of(2_000, 1,1),
                2_000, 0.4f, 10_000);
        System.out.println("Calcular nomina de Vendedor: "+ vendedor.calcularNomina());

        Operador operador = new Operador("8978457Y", "Ana Flores",
                LocalDate.of(1999,1,1),
                LocalDate.of(2019,1,1), 1_500,29,2 );
        System.out.println("Calcular nomina de Operador" + operador.calcularNomina());
    }
}
