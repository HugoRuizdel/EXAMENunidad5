package TiendaDeInformatica;

import java.util.Date;

public class Pedido {
    Date fecha;
    Estado estado;
    Double importetotal;

    public Pedido(Date fecha, Estado estado, Double importetotal) {
        this.fecha = fecha;
        this.estado = estado;
        this.importetotal = importetotal;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public Double getImportetotal() {
        return importetotal;
    }

    public void setImportetotal(Double importetotal) {
        this.importetotal = importetotal;
    }
}
