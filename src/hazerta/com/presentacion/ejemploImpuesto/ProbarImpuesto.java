package hazerta.com.presentacion.ejemploImpuesto;

import hazerta.com.modelo.ejemploImpuesto.*;

import java.util.ArrayList;
import java.util.List;

public class ProbarImpuesto {
    public static void main(String[] args) {


        Producto p1 = new Producto();
        p1.setNombre("producto1");
        p1.setPrecio(20);

        List<Producto> listProducto = new ArrayList<>();
        listProducto.add(p1);

        Impuesto impuesto = new IvaGeneral();
        Factura f1 = new Factura();
        f1.setListProducto(listProducto);
        f1.setImpuesto(impuesto);

        System.out.println("Total factura :"+ f1.calcularTotalFactura());

        Impuesto impuesto1 = new IvaSuperReducido();
        Factura f2 = new Factura();
        f2.setListProducto(listProducto);
        f2.setImpuesto(impuesto1);

        System.out.println("Total factura2 :"+ f2.calcularTotalFactura());
    }
}
