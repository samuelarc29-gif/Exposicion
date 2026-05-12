class ConfiguracionSistema {

    private static ConfiguracionSistema instancia;

    private String nombreSistema;

    private ConfiguracionSistema() {
        nombreSistema = "Sistema de Patrones de Diseño";
    }

    public static ConfiguracionSistema getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionSistema();
        }
        return instancia;
    }

    public void mostrarConfiguracion() {
        System.out.println("Nombre del sistema: " + nombreSistema);
    }
}

public class SingletonExample {

    public static void configurarSistema() {
        ConfiguracionSistema config1 = ConfiguracionSistema.getInstancia();
        ConfiguracionSistema config2 = ConfiguracionSistema.getInstancia();

        config1.mostrarConfiguracion();

        if (config1 == config2) {
            System.out.println("Ambos objetos usan la misma instancia.");
        }
    }
}
