package sistemaDeRegistroEventos.evento;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;

@ApplicationScoped
public class RegistroEventoService {

    @Inject
    Instance<Auditoria> auditorias;

    public void registrar(Usuario usuario, Evento evento) {

        System.out.println("==== REGISTRANDO EVENTO ====");

        System.out.println("Usuario: " + usuario.getNombre());
        System.out.println("Correo: " + usuario.getCorreo());

        System.out.println("Evento: " + evento.getDescripcion());
        System.out.println("Tipo: " + evento.getTipo());

        for (Auditoria a : auditorias) {

            TipoEvento tipo = a.getClass().getAnnotation(TipoEvento.class);

            System.out.println("Auditoria encontrada: " + a.getClass().getSimpleName());

            if (tipo.value().equals(evento.getTipo())) {

                System.out.println("Auditoria ejecutada");

                a.registrar(usuario, evento);

            }

        }

        System.out.println("FIN DEL REGISTRO"); 

    }

}