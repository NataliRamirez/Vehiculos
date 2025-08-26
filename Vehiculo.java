package Vehiculos;

import java.util.Scanner;

public class Vehiculo {
    
    private String marca;
    private String modelo;
    private Integer año;
    private String placa;
    private String color;
    private String aceleracion;
    public Scanner scanner;

    public Vehiculo(String marca, String modelo, Integer año, String placa, String color, String aceleracion){

        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.placa = placa;
        this.color = color;
        this.aceleracion = aceleracion;
        this.scanner = new Scanner(System.in);

    } 

    public String getmarca() {
        return marca;
    }

    public String getmodelo() {
        return modelo;
    }

    public Integer getaño() {
        return año;
    }

    public String getplaca() {
        return placa;
    }

    public String getcolor() {
        return color;
    }

    public String getaceleracion() {
        return aceleracion;
    }

    public void infoVehiculo(){
        
        System.out.println("-----Información del Vehículo-----");
        System.out.println("Marca: "+getmarca());
        System.out.println("Modelo: "+getmodelo());
        System.out.println("Año: "+getaño());
        System.out.println("Placa: "+getplaca());
        System.out.println("Color del vehículo: "+getcolor());

    }

    public void aceleracionVehiculo(){
        System.out.println("-----Iniciando Aceleración del Vehículo-----");
        System.out.println(getaceleracion());
        System.out.println("----------");
    }

}
