package com.cursojava.poo;

public class Furgoneta extends Coche {

    private double pesoCarga;
    private int plazasExtra;

    public Furgoneta(int plazasEx, double carga) {
        super(2.7, 180200.0);
        pesoCarga = carga;
        plazasExtra = plazasEx;
    }

    public double getPesoCarga() {
        return pesoCarga;
    }

    public int getPlazasExtra() {
        return plazasExtra;
    }

}
