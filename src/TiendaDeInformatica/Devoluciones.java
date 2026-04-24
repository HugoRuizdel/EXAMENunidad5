package TiendaDeInformatica;

import java.util.Date;

public class Devoluciones {
    Date fecha;
    String motivo;
    EstadoDevolucion estado;

    public Devoluciones(Date fecha, String motivo, EstadoDevolucion estado) {
        this.fecha = fecha;
        this.motivo = motivo;
        this.estado = estado;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public EstadoDevolucion getEstado() {
        return estado;
    }

    public void setEstado(EstadoDevolucion estado) {
        this.estado = estado;
    }

    public void pedidosAsociados(Pedido p){
        System.out.println("Fecha del pedido: "+p.getFecha());
    }
}
