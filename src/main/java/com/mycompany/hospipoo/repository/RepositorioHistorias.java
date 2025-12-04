/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospipoo.repository;

/**
 *
 * @author miler
 */

import com.mycompany.hospipoo.model.HistoriaClinica;
import java.util.ArrayList;
import java.util.List;

public class RepositorioHistorias {
    private List<HistoriaClinica> listaHistorias = new ArrayList<>();

    public void guardar(HistoriaClinica h) {
        listaHistorias.add(h);
    }

    public List<HistoriaClinica> listar() {
        return listaHistorias;
    }

    public int totalHistorias() {
        return listaHistorias.size();
    }
}
