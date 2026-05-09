package sistemaDeRegistroEventos.evento;import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@TipoEvento("C")
@Priority(3)

public class AuditoriaMail implements Auditoria {

    @Override
    public void registrar(Usuario usuario, Evento evento) {

        System.out.println("EVENTO CRITICO");
        System.out.println("AUDITORIA POR MAIL");

        System.out.println(usuario.getNombre());
        System.out.println(evento.getDescripcion());

    }

}