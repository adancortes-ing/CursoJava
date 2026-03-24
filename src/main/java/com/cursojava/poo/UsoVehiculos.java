package com.cursojava.poo;

import com.cursojava.poo.Coche;

public class UsoVehiculos {
    
    public static void main(String[] args) {
        
        Coche coche1 = new Coche();
        
        coche1.setColor("Rosa");
        
        System.out.println("Modelo: " + coche1.getModelo());
        System.out.println("Peso: " + coche1.getPeso() + "Kg.");
        System.out.println("Largo: " + coche1.getLargoMts());
        System.out.println("Color: " + coche1.getColor());
        System.out.println("Precio base: $" + coche1.getPrecioFinal());
        
        coche1.setAsientosPiel("SI");
        coche1.setClima("SI");
        
        System.out.println(coche1.isAsientosPiel());
        System.out.println(coche1.isClima());
        
        System.out.println("Precio Total: $" + coche1.getPrecioFinal());
        
        Furgoneta kangoo = new Furgoneta(1, 600.0);
        kangoo.setColor("Amarillo");
        kangoo.setModelo(2014);
        kangoo.setClima("si");
        
        System.out.println("Coche tiene: " + coche1.getRuedas() + " ruedas, y cuesta: $" + coche1.getPrecioFinal());
        System.out.println("Furgoneta: modelo " + kangoo.getModelo() + " y es de color " + kangoo.getColor() + "su precio base es de: " + kangoo.precioBase +  "su precio es de: " + kangoo.getPrecioFinal()
        + " La furgoneta mide: " + kangoo.getLargoMts() + " con una carga maxima de: " + kangoo.getPesoCarga() + "Kg.");
        
    }
    
}
