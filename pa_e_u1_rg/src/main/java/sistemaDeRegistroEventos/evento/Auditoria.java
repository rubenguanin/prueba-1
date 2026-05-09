package sistemaDeRegistroEventos.evento;

public interface Auditoria {

    void registrar(Usuario usuario, Evento evento);

}