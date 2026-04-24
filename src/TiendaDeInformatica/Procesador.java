package TiendaDeInformatica;

public class Procesador extends Producto{
    Double velocidad;
    Double capacidad;

    public Procesador(int codigo, String nombre, String descripcion, Double preciobase, int stock, Double velocidad, Double capacidad) {
        super(codigo, nombre, descripcion, preciobase, stock);
        this.velocidad = velocidad;
        this.capacidad = capacidad;
    }

    public Double getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(Double velocidad) {
        this.velocidad = velocidad;
    }

    public Double getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Double capacidad) {
        this.capacidad = capacidad;
    }
}
