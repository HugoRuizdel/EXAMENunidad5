package TiendaDeInformatica;

public class DiscoDuro extends Producto{
    Double almacenamiento;
    TipoTecnologia tecnologia;

    public DiscoDuro(int codigo, String nombre, String descripcion, Double preciobase, int stock, Double almacenamiento, TipoTecnologia tecnologia) {
        super(codigo, nombre, descripcion, preciobase, stock);
        this.almacenamiento = almacenamiento;
        this.tecnologia = tecnologia;
    }

    public Double getAlmacenamiento() {
        return almacenamiento;
    }

    public void setAlmacenamiento(Double almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    public TipoTecnologia getTecnologia() {
        return tecnologia;
    }

    public void setTecnologia(TipoTecnologia tecnologia) {
        this.tecnologia = tecnologia;
    }
}
