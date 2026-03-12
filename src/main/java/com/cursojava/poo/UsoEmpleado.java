package com.cursojava.poo;

import java.util.*;
import javax.swing.JOptionPane;

public class UsoEmpleado {

    public static void main(String[] args) {

        String nombreNuevo = JOptionPane.showInputDialog("Ingresa el nombre");
        double sueldoNuevo = Double.parseDouble(JOptionPane.showInputDialog("Ingresa el sueldo"));

        Empleado empleado1 = new Empleado(nombreNuevo, sueldoNuevo, 2026, 3, 10);

        System.out.println("El nuevo empleado es: " + empleado1.getNombre());
        System.out.println("Con un sueldo de: $" + empleado1.getSueldo());
        System.out.println("Ingreso el dia: " + empleado1.getFechaAlta());

    }

}

class Empleado {

    private String nombre;
    private double sueldo;
    private Date fechaAlta;

    public Empleado(String nombre, double sueldo, int anio, int mes, int dia) {

        this.nombre = nombre;
        this.sueldo = sueldo;

        GregorianCalendar fecha = new GregorianCalendar(anio, mes - 1, dia);

        this.fechaAlta = fecha.getTime();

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
