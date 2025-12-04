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

public class HistoriaClinica {
    private static int contador = 1;

    private int idHistoria;
    private LocalDateTime fechaHora;

    private Paciente paciente;
    private OrdenServicio ordenAsociada;

    private String notaClinica; // antecedentes, observaciones, tratamiento
    private Usuario medicoTratante;

    public HistoriaClinica(Paciente paciente,
                           OrdenServicio ordenAsociada,
                           String notaClinica,
                           Usuario medicoTratante) {

        this.idHistoria = contador++;
        this.fechaHora = LocalDateTime.now();

        this.paciente = paciente;
        this.ordenAsociada = ordenAsociada;
        this.notaClinica = notaClinica;
        this.medicoTratante = medicoTratante;
    }

    public int getIdHistoria() { return idHistoria; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public Paciente getPaciente() { return paciente; }
    public OrdenServicio getOrdenAsociada() { return ordenAsociada; }
    public String getNotaClinica() { return notaClinica; }
    public Usuario getMedicoTratante() { return medicoTratante; }

    @Override
    public String toString() {
        return "Historia #" + idHistoria + " | Paciente: " + paciente.getNombre() +
                " | Fecha: " + fechaHora;
    }
}
