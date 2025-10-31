package hazerta.com.modelo.ejemploProducto;

public class Producto {
    //atributos
    private int idProducto;
    private String nombreProducto;
    protected float cantidadProducto;
    protected float precio;

    // constructor por defecto
    public Producto() {
    }
    //sobrecarga del constructor
    public Producto (int idProducto, String nombreProducto, float cantidadProducto, float precio){
        this.idProducto = idProducto;
        this.nombreProducto = nombreProducto;
        this.cantidadProducto = cantidadProducto;
        this.precio = precio;
    }

    //getters y setters
    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public float getCantidadProducto() {
        return cantidadProducto;
    }

    public void setCantidadProducto(float cantidadProducto) {
        this.cantidadProducto = cantidadProducto;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    //metodos
    public String mostrarInfo (){
        return "Id: " + idProducto + " Nombre del Producto: " + nombreProducto + " Cantidad existencia: " + cantidadProducto + " Precio:" + precio;
    }
   }
