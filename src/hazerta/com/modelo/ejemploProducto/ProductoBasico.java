package hazerta.com.modelo.ejemploProducto;

public class ProductoBasico  extends Producto{
    private float porcetajeIva = 0.04f;

    public float getPorcetajeIva() {
        return porcetajeIva;
    }

    public void setPorcetajeIva(float porcetajeIva) {
        this.porcetajeIva = porcetajeIva;
    }

    //metodo sobreescribir el metodo del padre

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + " Porcentaje de IVA:" +porcetajeIva;
    }

    //cuando el atributo en la superclase es privado tengo que utilizar el super.....
//
//    public float calcularIVA(){
//        return super.getPrecio() * porcetajeIva;
//    }
//
    //si pongo el atributo protected puedo utilizarlo directamente
    public float calcularIVA(){
        return precio * porcetajeIva;
    }

    public float calcularIVA(float cantidad){
        return calcularIVA() * cantidad;
    }
}
