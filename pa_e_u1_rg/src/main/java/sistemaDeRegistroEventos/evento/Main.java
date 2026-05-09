package sistemaDeRegistroEventos.evento;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private RegistroEventoService service;

        @Override
        public int run(String... args) {

            Usuario u1 = new Usuario("Ruben", "ruben@gmail.com");

            Evento e1 = new Evento("Servidor caido", "C");

            service.registrar(u1, e1);

            return 0;
        }

    }

}