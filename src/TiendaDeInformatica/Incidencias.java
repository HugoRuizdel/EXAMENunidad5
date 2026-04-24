package TiendaDeInformatica;

import java.util.Date;

public class Incidencias {
    String descripcion;
    Date fecha;
    EstadoIncidencias estadoIncidencias;

    public Incidencias(String descripcion, Date fecha, EstadoIncidencias estadoIncidencias) {
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.estadoIncidencias = estadoIncidencias;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public EstadoIncidencias getEstadoIncidencias() {
        return estadoIncidencias;
    }

    public void setEstadoIncidencias(EstadoIncidencias estadoIncidencias) {
        this.estadoIncidencias = estadoIncidencias;
    }

    public void clientesAsociados(Cliente c){
        System.out.println("Identificador del cliente: "+c.identificador+"\nNombre: "+c.nombre);
    }
}
