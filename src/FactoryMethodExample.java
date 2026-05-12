interface Vehiculo {
    void mover();
}

class Carro implements Vehiculo {
    public void mover() {
        System.out.println("El carro se mueve por la carretera.");
    }
}

class Moto implements Vehiculo {
    public void mover() {
        System.out.println("La moto se mueve rápidamente.");
    }
}

class FabricaVehiculo {

    public static Vehiculo crearVehiculo(String tipo) {

        if (tipo.equalsIgnoreCase("carro")) {
            return new Carro();
        } else if (tipo.equalsIgnoreCase("moto")) {
            return new Moto();
        } else {
            throw new IllegalArgumentException("Tipo de vehículo no válido.");
        }
    }
}

public class FactoryMethodExample {

    public static void ejecutar() {
        Vehiculo vehiculo1 = FabricaVehiculo.crearVehiculo("carro");
        Vehiculo vehiculo2 = FabricaVehiculo.crearVehiculo("moto");

        vehiculo1.mover();
        vehiculo2.mover();
    }
}
