public class Main {
    public static void main(String[] args) {

        System.out.println("=== EJEMPLO SINGLETON ===");
        SingletonExample.configurarSistema();

        System.out.println("\n=== EJEMPLO FACTORY METHOD ===");
        FactoryMethodExample.ejecutar();

        System.out.println("\n=== EJEMPLO OBSERVER ===");
        ObserverExample.ejecutar();
    }
}
