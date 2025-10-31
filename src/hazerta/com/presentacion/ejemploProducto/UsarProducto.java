package hazerta.com.presentacion.ejemploProducto;

import hazerta.com.modelo.ejemploProducto.Producto;
import hazerta.com.modelo.ejemploProducto.ProductoBasico;

public class UsarProducto {
    public static void main(String[] args) {
        // instanciar la clase
        Producto p1 = new Producto();
       /* p1.nombreProducto = "Ratón";
        p1.idProducto = 1;
        p1.cantidadProducto = 20;*/

        p1.setIdProducto(1);
        p1.setNombreProducto("Ratón");
        p1.setCantidadProducto(20);
        p1.setPrecio(33);
        // llamada al metodo
        System.out.println( p1.mostrarInfo());

        Producto p2  = new Producto(3, "Teclado", 15, 15);
        System.out.println(p2.mostrarInfo());


        ProductoBasico pb1 = new ProductoBasico();
        pb1.setIdProducto(2);
        pb1.setNombreProducto("Zanahorias");
        pb1.setCantidadProducto(30);
        pb1.setPrecio(0.85f);

        System.out.println(pb1.mostrarInfo());
        System.out.println(pb1.calcularIVA());
        System.out.println(pb1.calcularIVA(5));
    }
}

