/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospipoo.repository;

/**
 *
 * @author miler
 */

import com.mycompany.hospipoo.model.OrdenServicio;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class RepositorioOrdenes {
    private List<OrdenServicio> listaOrdenes = new ArrayList<>();

    public void guardar(OrdenServicio o) {
        listaOrdenes.add(o);
    }

    public List<OrdenServicio> listar() {
        return listaOrdenes;
    }

    public Optional<OrdenServicio> buscarPorId(int id) {
        return listaOrdenes.stream().filter(o -> o.getIdOrden() == id).findFirst();
    }
    public boolean tieneOrden(String documentoPaciente, String servicio) {
        return listaOrdenes.stream()
                .anyMatch(o ->
                        o.getPaciente().getDocumento().equals(documentoPaciente)
                        && o.getServicio().equalsIgnoreCase(servicio)
                );
    }
    
    public List<OrdenServicio> buscarPorDocumentoPaciente(String documento) {
        return listaOrdenes.stream()
                .filter(o -> o.getPaciente().getDocumento().equals(documento))
                .collect(Collectors.toList());
    }

    /**
     * Retorna true si existe al menos una orden de "Medicina General" para el paciente.
     */
    public boolean tieneConsultaMedicinaGeneral(String documentoPaciente) {
        return listaOrdenes.stream()
                .anyMatch(o -> o.getPaciente().getDocumento().equals(documentoPaciente)
                        && o.getServicio().equalsIgnoreCase("Medicina General"));
    }

    /**
     * Cuenta cuántas órdenes son remisiones (es decir, NO Medicina General).
     */
    public long contarRemisiones() {
        return listaOrdenes.stream()
                .filter(o -> !o.getServicio().equalsIgnoreCase("Medicina General"))
                .count();
    }

    /**
     * Cantidad de órdenes creadas (total).
     */
    public int totalOrdenes() {
        return listaOrdenes.size();
    }
}