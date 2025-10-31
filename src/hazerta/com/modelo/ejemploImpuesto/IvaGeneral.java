package hazerta.com.modelo.ejemploImpuesto;

public class IvaGeneral implements Impuesto{
    @Override
    public double calcularImpuesto(Producto p1) {
        return p1.getPrecio() + (p1.getPrecio() *0.19);
    }
}
