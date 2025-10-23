package transporte;

public class Main {
    public static void main(String[] args) {
        EmpresaTransporte empresa = new EmpresaTransporte("Transporte Mercedes");

        Vehiculo v1 = new Auto("ABC123", "Toyota", 5, 5);
        Vehiculo v2 = new Camion("DEF456", "Mercedes", 20, 12.5);
        Vehiculo v3 = new Auto("GHI789", "Ford", 4, 4);

        empresa.agregarVehiculo(v1);
        empresa.agregarVehiculo(v2);
        empresa.agregarVehiculo(v3);

        System.out.println("Flota Original ");
        empresa.mostrarFlota();

        System.out.println("\n Ordenada por Capacidad ");
        empresa.ordenarPorCapacidad();
        empresa.mostrarFlota();

        System.out.println("\n Buscar por Tipo ");
        empresa.buscarPorTipo("Auto");

        System.out.println("\n Capacidad Total ");
        System.out.println("Total: " + empresa.calcularCapacidadTotal());
    }
}
