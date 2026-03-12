package com.cursojava.poo;

import com.cursojava.poo.Coche;

public class UsoCoche {
    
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
        
    }
    
}
