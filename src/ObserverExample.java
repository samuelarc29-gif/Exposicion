import java.util.ArrayList;
import java.util.List;

interface Observador {
    void actualizar(String mensaje);
}

class Suscriptor implements Observador {

    private String nombre;

    public Suscriptor(String nombre) {
        this.nombre = nombre;
    }

    public void actualizar(String mensaje) {
        System.out.println(nombre + " recibió la notificación: " + mensaje);
    }
}

class CanalYoutube {

    private List<Observador> suscriptores = new ArrayList<>();

    public void agregarSuscriptor(Observador observador) {
        suscriptores.add(observador);
    }

    public void subirVideo(String titulo) {
        System.out.println("El canal subió un nuevo video: " + titulo);
        notificarSuscriptores(titulo);
    }

    private void notificarSuscriptores(String mensaje) {
        for (Observador observador : suscriptores) {
            observador.actualizar(mensaje);
        }
    }
}

public class ObserverExample {

    public static void ejecutar() {
        CanalYoutube canal = new CanalYoutube();

        Suscriptor s1 = new Suscriptor("Samuel");
        Suscriptor s2 = new Suscriptor("Juan David");
        Suscriptor s3 = new Suscriptor("Montes");

        canal.agregarSuscriptor(s1);
        canal.agregarSuscriptor(s2);
        canal.agregarSuscriptor(s3);

        canal.subirVideo("Patrones de Diseño en Java");
    }
}
