/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospipoo.controller;

import com.mycompany.hospipoo.exceptions.HistoriaSinOrdenException;
import com.mycompany.hospipoo.exceptions.OrdenNoValidaException;
import com.mycompany.hospipoo.exceptions.UsuarioNoAutorizadoException;
import com.mycompany.hospipoo.model.HistoriaClinica;
import com.mycompany.hospipoo.model.OrdenServicio;
import com.mycompany.hospipoo.model.Usuario;
import com.mycompany.hospipoo.repository.RepositorioHistorias;
import com.mycompany.hospipoo.repository.RepositorioOrdenes;
import java.util.Optional;

/**
 *
 * @author miler
 */
public class HistoriaController {
    private RepositorioHistorias repoHistorias;
    private RepositorioOrdenes repoOrdenes;

    public HistoriaController(RepositorioHistorias rh, RepositorioOrdenes ro) {
        this.repoHistorias = rh;
        this.repoOrdenes = ro;
    }

    public HistoriaClinica crearHistoria(int idOrden,
                                         String nota,
                                         Usuario creador)
            throws OrdenNoValidaException,
                   UsuarioNoAutorizadoException,
                   HistoriaSinOrdenException {

        // Validar que el usuario sea médico según su rol
        if (!"MEDICO".equalsIgnoreCase(creador.getRol())) {
            throw new UsuarioNoAutorizadoException("Solo un médico puede crear una historia clínica.");
        }

        Optional<OrdenServicio> opt = repoOrdenes.buscarPorId(idOrden);

        if (!opt.isPresent()) {
            throw new OrdenNoValidaException("El ID de la orden no existe.");
        }

        OrdenServicio orden = opt.get();

        if (orden == null) {
            throw new HistoriaSinOrdenException("Se debe asociar una orden válida a la historia clínica.");
        }

        if (nota.trim().isEmpty()) {
            throw new HistoriaSinOrdenException("La nota clínica no puede estar vacía.");
        }

        // Crear historia usando Usuario en vez de Medico
        HistoriaClinica historia = new HistoriaClinica(
                orden.getPaciente(),
                orden,
                nota,
                creador
        );

        repoHistorias.guardar(historia);
        return historia;
    }

    public int totalHistorias() {
        return repoHistorias.totalHistorias();
    }

    public java.util.List<HistoriaClinica> listar() {
        return repoHistorias.listar();
    }
}
