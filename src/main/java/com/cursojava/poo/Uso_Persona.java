package com.cursojava.poo;

import java.util.Date;
import java.util.GregorianCalendar;

public class Uso_Persona {

    public static void main(String[] args) {

        Persona[] personas = {
            new Empleado2("Veronica Giovanna", "Mujer", 8900, 2022, 12, 5),
            new Alumno("Fernando Bastian", "Niño", "Estudiante primaria"),
            new Empleado2("Adan Cortes", "Hombre", 7600, 2016, 5, 15),
            new Alumno("Sofia Isabela", "Niña", "Estudiante")
        };

        for (Persona p : personas) {
            System.out.println("Nombre: " + p.getNombre() + " Genero: " + p.getGenero());
            p.mostrarInfo();
            System.out.println("-------------------------------------------");
        }

    };

}

 abstract class Persona {

    private String nombre;
    private String genero;

    public Persona(String nombre, String genero) {
        this.nombre = nombre;
        this.genero = genero;
    }

    public String getNombre() {
        return nombre;
    }

    public String getGenero() {
        return genero;
    }

    public abstract void mostrarInfo();
}

class Empleado2 extends Persona {

    private double salario;
    private Date fechaAlta;

    public Empleado2(String nombre, String genero, double salario, int anio, int mes, int dia) {
        super(nombre, genero);
        this.salario = salario;
        GregorianCalendar fecha = new GregorianCalendar(anio, mes - 1, dia);

        this.fechaAlta = fecha.getTime();

    }

    public void mostrarInfo() {
        System.out.println("Salario: " + salario + "  Fecha de Alta: " + fechaAlta);
    }

}

class Alumno extends Persona {

    private String carrera;

    public Alumno(String nombre, String genero, String carrera) {
        super(nombre, genero);
        this.carrera = carrera;
    }

    public void mostrarInfo() {
        System.out.println("Carrera: " + carrera);
    }

}
