package com.cursojava;

public class Constantes {

    public static void main(String[] args) {

        Empleados empleado1 = new Empleados("Adan Cortes");
        Empleados empleado2 = new Empleados("Fernando Bastian");
        Empleados empleado3 = new Empleados("Veronica Gioivanna");

        empleado1.imprimirDatos();
        empleado2.imprimirDatos();
        empleado3.imprimirDatos();

        Empleados.siguienteID();
        System.out.println(Math.random()*100);

    }
}

final class Empleados {
    private static int idNuevo = 1;

    public Empleados(String nombre) {
        this.nombre = nombre;
        seccion = "Administración";
        id = idNuevo;
        
        idNuevo++;
        
    }

    private final String nombre;
    private String seccion;
    private final int id;

    public void setSeccion(String seccion) {
        this.seccion = seccion;
    }
    
    public void imprimirDatos(){
        System.out.println("id de empleado: " + id + " Nombre: " + nombre + " Sección: " + seccion);        
    }
    
    public static void siguienteID(){
        System.out.println("El siguiente id es: " + idNuevo);
    }
}
