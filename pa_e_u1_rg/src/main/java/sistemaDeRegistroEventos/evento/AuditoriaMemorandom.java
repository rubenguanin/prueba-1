package sistemaDeRegistroEventos.evento;
import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@TipoEvento("N")
@Priority(2)
public class AuditoriaMemorandom implements Auditoria {

    @Override
    public void registrar(Usuario usuario, Evento evento) {

        System.out.println("EVENTO NORMAL");
        System.out.println("AUDITORIA EN MEMORIA");

        System.out.println(usuario.getNombre());
        System.out.println(evento.getDescripcion());

    }

}