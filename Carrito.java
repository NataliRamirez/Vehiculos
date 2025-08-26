package Vehiculos;

public class Carrito extends Vehiculo{

    private Integer puerta;

    public Carrito(String marca, String modelo, Integer año, String placa, String color, String aceleracion, Integer puerta) {

        super(marca, modelo, año, placa, color, aceleracion);
        this.puerta = puerta;

    }

    public Integer getpuerta() {
        return puerta;
    }

    @Override
    
    public void infoVehiculo(){

        super.infoVehiculo();
        System.out.println("Cantidad de puertas: "+getpuerta());
        System.out.println("-----------------------------------");

    }

}

