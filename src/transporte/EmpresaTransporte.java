package transporte;

import java.util.ArrayList;

public class EmpresaTransporte {
    private String nombre;
    private ArrayList<Vehiculo> flota;

    public EmpresaTransporte(String nombre) {
        this.nombre = nombre;
        this.flota = new ArrayList<>();
    }

       public String getNombre() {
        return nombre;
    }

    public void agregarVehiculo(Vehiculo v) {
        flota.add(v);
    }

    public void mostrarFlota() {
        for (Vehiculo v : flota) {
            System.out.println(v.mostrarDatos());
        }
    }

    public int calcularCapacidadTotal() {
        int total = 0;
        for (Vehiculo v : flota) {
            total += v.getCapacidad();
        }
        return total;
    }

    public void ordenarPorCapacidad() {
        for (int i = 0; i < flota.size() - 1; i++) {
            for (int j = 0; j < flota.size() - 1 - i; j++) {
                if (flota.get(j).getCapacidad() < flota.get(j + 1).getCapacidad()) {
                    Vehiculo aux = flota.get(j);
                    flota.set(j, flota.get(j + 1));
                    flota.set(j + 1, aux);
                }
            }
        }
    }

    public void buscarPorTipo(String tipo) {
        boolean encontrado = false;
        for (Vehiculo v : flota) {
            if (v.getClass().getSimpleName().equalsIgnoreCase(tipo)) {
                System.out.println(v.mostrarDatos());
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontraron vehículos del tipo: " + tipo);
        }
    }
}
