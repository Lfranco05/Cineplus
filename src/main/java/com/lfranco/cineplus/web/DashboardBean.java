package com.lfranco.cineplus.web;

import com.lfranco.cineplus.service.DashboardService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named
@RequestScoped
public class DashboardBean implements Serializable {

    @Inject
    private DashboardService dashboardService;

    public long getTotalTitulos() { return dashboardService.totalTitulos(); }

    public long getTotalGeneros() { return dashboardService.totalGeneros(); }

    public long getTotalArchivos() { return dashboardService.totalArchivos(); }

    public long getTitulosConPoster() { return dashboardService.titulosConPoster(); }

    public long getTitulosUltimoMes() { return dashboardService.titulosUltimoMes(); }

    public List<Object[]> getConteoPorTipo() { return dashboardService.conteoPorTipo(); }
}