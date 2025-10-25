package com.lfranco.cineplus.service;

import com.lfranco.cineplus.entity.MediaTitle;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.time.Year;
import java.util.List;

@Stateless
public class MediaTitleService {

    @PersistenceContext(unitName = "CineplusPU")
    private EntityManager em;

    // Crear o actualizar un título
    public void guardar(MediaTitle title) throws IllegalArgumentException {
        validarReglas(title);

        if (title.getMediaTitleId() == null) {
            em.persist(title);
        } else {
            em.merge(title);
        }
    }

    // Validaciones de negocio
    private void validarReglas(MediaTitle t) {
        int currentYear = Year.now().getValue();

        if (t.getTitleName() == null || t.getTitleName().isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío.");
        }
        if (t.getTitleType() == null) {
            throw new IllegalArgumentException("Debe indicar si es película o serie.");
        }
        if (t.getReleaseYear() == null || t.getReleaseYear() > currentYear) {
            throw new IllegalArgumentException("El año de lanzamiento no puede ser futuro.");
        }
        if (t.getGenres() == null || t.getGenres().isEmpty()) {
            throw new IllegalArgumentException("Debe asignar al menos un género.");
        }
    }

    // Obtener todos los títulos
    public List<MediaTitle> listar() {
        return em.createQuery("SELECT t FROM MediaTitle t ORDER BY t.createdAt DESC", MediaTitle.class)
                .getResultList();
    }

    // Buscar por ID
    public MediaTitle buscarPorId(Long id) {
        return em.find(MediaTitle.class, id);
    }

    // Eliminar título
    public void eliminar(Long id) {
        MediaTitle t = buscarPorId(id);
        if (t != null) em.remove(t);
    }
}