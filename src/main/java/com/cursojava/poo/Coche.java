package com.cursojava.poo;

public class Coche {

    private int modelo;
    private double peso;
    private double pesoBase;
    private double largoMts;
    private String color;
    private final int ruedas;
    private boolean clima;
    private boolean asientosPiel;
    public double precioBase;
    private double precioFinal;

    public Coche() {
        this.modelo = 2026;
        this.color = "Blanco";
        this.pesoBase = 1376.2;
        this.largoMts = 3.4;
        this.ruedas = 4;
        this.precioBase = 218500.0;

        peso = pesoBase;
        precioFinal = precioBase;
    }

    public Coche(double largo, double precioBase) {
        this();
        largoMts = largo;
        this.precioBase = precioBase;

    }

    public int getModelo() {
        return modelo;
    }

    public void setModelo(int modelo) {
        this.modelo = modelo;
    }

    public double getPeso() {
        return peso;
    }

    private void setPeso() {
        if (asientosPiel) {
            pesoBase += 30;
        }

        if (clima) {
            pesoBase += 90;
        }

        peso = pesoBase;
    }

    public double getLargoMts() {
        return largoMts;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getRuedas() {
        return ruedas;
    }

    public String isClima() {
        if (clima == true) {
            return "El coche tiene aire acondicionado";
        } else {
            return "El coche no tiene aire acondicionado";
        }
    }

    public void setClima(String clima) {
        if (clima.equalsIgnoreCase("si")) {
            this.clima = true;
        } else {
            this.clima = false;
        }

        setPeso();
        setPrecioFinal();
    }

    public String isAsientosPiel() {
        if (asientosPiel) {
            return "El coche incluye asientos de piel";
        } else {
            return "El coche no incluye asientos de piel";
        }
    }

    public void setAsientosPiel(String asientosPiel) {
        if (asientosPiel.equalsIgnoreCase("Si")) {
            this.asientosPiel = true;

        } else {
            this.asientosPiel = false;
        }

        setPeso();
        setPrecioFinal();
    }

    public double getPrecioFinal() {
        return precioFinal;
    }

    private void setPrecioFinal() {
        if (asientosPiel) {
            precioFinal = precioBase + 9850.0;
        } else {
            precioFinal = precioBase;
        }

        if (clima) {
            precioFinal += 22300.0;
        }
    }

}
