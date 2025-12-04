/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospipoo.model;

/**
 *
 * @author miler
 */
import java.time.LocalDateTime;

public class OrdenServicio {
    private static int contador = 1;
    private int idOrden;
    private LocalDateTime fechaHora;
    private Paciente paciente;
    private String servicio;         
    private Usuario creadoPor;        
    private String cargoCreador;      
    private OrdenServicio remision;

    public OrdenServicio(Paciente paciente, String servicio, Usuario creadoPor, String cargoCreador) {
        this.idOrden = contador++;
        this.fechaHora = LocalDateTime.now();
        this.paciente = paciente;
        this.servicio = servicio;
        this.creadoPor = creadoPor;
        this.cargoCreador = cargoCreador;
    }

    public int getIdOrden() { return idOrden; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public Paciente getPaciente() { return paciente; }
    public String getServicio() { return servicio; }
    public Usuario getCreadoPor() { return creadoPor; }
    public String getCargoCreador() { return cargoCreador; }
    
    public OrdenServicio getRemision() { return remision; }
    public void setRemision(OrdenServicio remision) { this.remision = remision; }
     
    @Override
    public String toString() {
        return "Orden #" + idOrden + " | " + servicio + " | Paciente: " + paciente.getNombre() + " | " + fechaHora;
    }
}