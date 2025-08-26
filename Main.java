package Vehiculos;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Vehiculo carro = new Carrito("Nissan", "X-Trail", 2000, "SIS999", "Rojo", "Ñiaunn", 4);
        Vehiculo moto = new Motico("Yamaha", "MT-07", 2023, "XYZ456", "Azul", "FIAUNNNNNNNNNN", 2);
        
        ArrayList<Vehiculo> Vehiculos = new ArrayList<>();
        Vehiculos.add(carro);
        Vehiculos.add(moto);

        for(Vehiculo x : Vehiculos) {
            x.infoVehiculo();
            x.aceleracionVehiculo();
            System.out.println();
        }
    }
}
