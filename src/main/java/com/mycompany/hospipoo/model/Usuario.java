/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospipoo.model;

/**
 *
 * @author miler
 */
public class Usuario {
    private String nombre;
    private String documento;
    private String contraseña;
    private String rol;

    public Usuario(String nombre, String documento, String contraseña, String rol) {
        this.nombre = nombre;
        this.documento = documento;
        this.contraseña = contraseña;
        this.rol = rol;
        
    }

    public String getRol() {
        return rol;
    } 

    public String getNombre() { return nombre; }
    public String getDocumento() { return documento; }
    public String getContraseña() { return contraseña; }
}


