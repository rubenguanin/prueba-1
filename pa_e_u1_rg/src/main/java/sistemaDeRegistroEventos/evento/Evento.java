package sistemaDeRegistroEventos.evento;
public class Evento {

    private String descripcion;
    private String tipo;

    public Evento(String descripcion, String tipo) {
        this.descripcion = descripcion;
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getTipo() {
        return tipo;
    }
}