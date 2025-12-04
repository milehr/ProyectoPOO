/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospipoo.model;

/**
 *
 * @author miler
 */
public class Paciente {
    private static int contador = 1;
    private int id;
    private String nombre;
    private String documento;
    private int edad;
    private String direccion;

    public Paciente(String nombre, String documento, int edad, String direccion) {
        this.id = contador++;
        this.nombre = nombre;
        this.documento = documento;
        this.edad = edad;
        this.direccion = direccion;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDocumento() { return documento; }
    public int getEdad() { return edad; }
    public String getDireccion() { return direccion; }

    @Override
    public String toString() {
        return id + " - " + nombre + " (" + documento + ")";
    }
}
