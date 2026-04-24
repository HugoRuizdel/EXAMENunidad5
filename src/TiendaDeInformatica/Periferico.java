package TiendaDeInformatica;

public class Periferico extends Producto{
    Double tamaño;
    String tipoconexion;

    public Periferico(int codigo, String nombre, String descripcion, Double preciobase, int stock, Double tamaño, String tipoconexion) {
        super(codigo, nombre, descripcion, preciobase, stock);
        this.tamaño = tamaño;
        this.tipoconexion = tipoconexion;
    }

    public Double getTamaño() {
        return tamaño;
    }

    public void setTamaño(Double tamaño) {
        this.tamaño = tamaño;
    }

    public String getTipoconexion() {
        return tipoconexion;
    }

    public void setTipoconexion(String tipoconexion) {
        this.tipoconexion = tipoconexion;
    }
}
