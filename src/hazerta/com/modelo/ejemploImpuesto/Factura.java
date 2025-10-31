package hazerta.com.modelo.ejemploImpuesto;

import java.util.List;

public class Factura {
    private Impuesto impuesto;
    private List<Producto> listProducto;

    public Factura() {
    }

    public Factura(Impuesto impuesto, List<Producto> listProducto) {
        this.impuesto = impuesto;
        this.listProducto = listProducto;
    }

    public Impuesto getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(Impuesto impuesto) {
        this.impuesto = impuesto;
    }

    public List<Producto> getListProducto() {
        return listProducto;
    }

    public void setListProducto(List<Producto> listProducto) {
        this.listProducto = listProducto;
    }

    public double calcularTotalFactura(){
        double total=0 ;

        for(Producto producto: listProducto ){
            total = total + impuesto.calcularImpuesto(producto);
        }
        return total;

    }
}
