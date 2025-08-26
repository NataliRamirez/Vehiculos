package Vehiculos;

public class Motico extends Vehiculo{
    
    private Integer llantas;

    public Motico(String marca, String modelo, Integer año, String placa, String color, String aceleracion, Integer llantas){
        super(marca, modelo, año, placa, color, aceleracion);

        this.llantas = llantas;

    }

    public Integer getllantas() {
        return llantas;
    }

    @Override
    
    public void infoVehiculo(){

        super.infoVehiculo();
        System.out.println("Cantidad de llantas: "+getllantas());
        System.out.println("-----------------------------------");

    }
}
