package TiendaDeInformatica;

public class Cliente {
    int identificador;
    String nombre;
    String correoelectronico;
    String direccion;
    Estado estado;

    public Cliente(int identificador, String nombre, String correoelectronico, String direccion, Estado estado) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.correoelectronico = correoelectronico;
        this.direccion = direccion;
        this.estado = estado;
    }

    public int getIdentificador() {
        return identificador;
    }

    public void setIdentificador(int identificador) {
        this.identificador = identificador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreoelectronico() {
        return correoelectronico;
    }

    public void setCorreoelectronico(String correoelectronico) {
        this.correoelectronico = correoelectronico;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }
}
