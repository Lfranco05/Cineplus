package com.lfranco.cineplus.service;

import com.lfranco.cineplus.entity.FileType;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.time.LocalDate;
import java.util.List;

@Stateless
public class DashboardService {

    @PersistenceContext(unitName = "CineplusPU")
    private EntityManager em;

    // Total de títulos
    public long totalTitulos() {
        return em.createQuery("SELECT COUNT(t) FROM MediaTitle t", Long.class)
                .getSingleResult();
    }

    // Películas vs Series
    public List<Object[]> conteoPorTipo() {
        return em.createQuery("""
            SELECT t.titleType, COUNT(t)
            FROM MediaTitle t
            GROUP BY t.titleType
        """, Object[].class).getResultList();
    }

    // Total de géneros
    public long totalGeneros() {
        return em.createQuery("SELECT COUNT(g) FROM MovieGenre g", Long.class)
                .getSingleResult();
    }

    // Total de archivos
    public long totalArchivos() {
        return em.createQuery("SELECT COUNT(f) FROM MediaFile f", Long.class)
                .getSingleResult();
    }

    // Títulos con póster asignado
    public long titulosConPoster() {
        return em.createQuery("""
            SELECT COUNT(DISTINCT f.mediaTitle)
            FROM MediaFile f
            WHERE f.fileType = :type AND f.active = true
        """, Long.class)
                .setParameter("type", FileType.POSTER)
                .getSingleResult();
    }

    // Títulos registrados en el último mes
    public long titulosUltimoMes() {
        LocalDate hace30dias = LocalDate.now().minusDays(30);
        return em.createQuery("""
            SELECT COUNT(t)
            FROM MediaTitle t
            WHERE t.createdAt >= :fecha
        """, Long.class)
                .setParameter("fecha", hace30dias.atStartOfDay())
                .getSingleResult();
    }
}