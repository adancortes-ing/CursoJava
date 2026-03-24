package com.cursojava.poo;

import java.util.*;

public class UsoEmpleado {

    public static void main(String[] args) {

        Empleado[] misEmpleados = {
            new Empleado("Pedro"),
            new Empleado("Daniel"),
            new Empleado("Adan Cortes", 3250, 2010, 3, 10),
            new Empleado("Fernando Bastian", 3640, 2007, 6, 15),
            new Empleado("Veronica Rubio", 4630, 2005, 12, 25),
            new Empleado("Sofia Isabela", 2460, 2008, 5, 14),
            new Empleado("Juan Diaz"),
            new Jefatura("Ramon Diaz", 5200, 2002, 4, 12)};

        for (Empleado e : misEmpleados) {
            System.out.print("Nombre de empleado: " + e.getNombre());
            System.out.println(", su sueldo inicial es: $" + e.getSueldo());
            e.subirSueldo(6);
        }

        System.out.println(
                "\nDespues de aumentar un 6% su sueldo, los datos quedan asi:");
        for (Empleado e : misEmpleados) {
            System.out.print("Nombre de empleado: " + e.getNombre());
            System.out.println(", su nuevo sueldo es: $" + e.getSueldo());
        }

    }

}

class Empleado {

    private String nombre;
    protected double sueldo;
    private Date fechaAlta;

    protected Empleado(String nombre, double sueldo, int anio, int mes, int dia) {

        this.nombre = nombre;
        this.sueldo = sueldo;

        GregorianCalendar fecha = new GregorianCalendar(anio, mes - 1, dia);

        this.fechaAlta = fecha.getTime();

    }

    protected Empleado(String nombre) {
        this.nombre = nombre;
        sueldo = 30000;
    }

    public void subirSueldo(double porcentaje) {
        double aumento = sueldo * porcentaje / 100;

        sueldo += aumento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public Date getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(Date fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

}

class Jefatura extends Empleado {

    public Jefatura(String nombre, double sueldo, int anio, int mes, int dia) {
        super(nombre, sueldo, anio, mes, dia);
    }

    public Jefatura(String nombre) {
        super(nombre);
    }
    
        public double getSueldo() {
        return sueldo+5000;
    }

}