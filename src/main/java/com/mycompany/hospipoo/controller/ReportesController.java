/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospipoo.controller;

/**
 *
 * @author miler
 */
import com.mycompany.hospipoo.model.OrdenServicio;
import com.mycompany.hospipoo.model.Paciente;
import com.mycompany.hospipoo.model.HistoriaClinica;
import com.mycompany.hospipoo.repository.RepositorioPacientes;
import com.mycompany.hospipoo.repository.RepositorioOrdenes;
import com.mycompany.hospipoo.repository.RepositorioHistorias;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportesController {

    private RepositorioPacientes repoPacientes;
    private RepositorioOrdenes repoOrdenes;
    private RepositorioHistorias repoHistorias;

    public ReportesController(RepositorioPacientes rp, RepositorioOrdenes ro, RepositorioHistorias rh) {
        this.repoPacientes = rp;
        this.repoOrdenes = ro;
        this.repoHistorias = rh;
    }

    // 1️⃣ Listar pacientes registrados
    public List<Paciente> listarPacientes() {
        return repoPacientes.listar();
    }

    // 2️⃣ Total de pacientes registrados
    public int totalPacientes() {
        return repoPacientes.listar().size();
    }

    // 3️⃣ Cantidad de órdenes de servicio creadas
    public int totalOrdenes() {
        return repoOrdenes.totalOrdenes();
    }

    // 4️⃣ Cantidad de remisiones realizadas
    public long totalRemisiones() {
        return repoOrdenes.contarRemisiones();
    }

    // 5️⃣ Cantidad de historias clínicas creadas
    public int totalHistorias() {
        return repoHistorias.totalHistorias();
    }

    // 6️⃣ Cantidad de consultas realizadas por médico y por especialidad
    public Map<String, Long> consultasPorMedico() {
        return repoOrdenes.listar().stream()
                .collect(Collectors.groupingBy(
                        o -> o.getCargoCreador() + " - " + o.getServicio(),
                        Collectors.counting()
                ));
    }
}