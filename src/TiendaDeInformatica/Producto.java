package TiendaDeInformatica;

public class Producto {
    int codigo;
    String nombre;
    String descripcion;
    Double preciobase;
    int stock;

    public Producto(int codigo, String nombre, String descripcion, Double preciobase, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.preciobase = preciobase;
        this.stock = stock;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPreciobase() {
        return preciobase;
    }

    public void setPreciobase(Double preciobase) {
        this.preciobase = preciobase;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void stockSuficiente(){}
    public void actualizarCantidadDisponible(){}
    public void getPrecioFinal(){}
}
