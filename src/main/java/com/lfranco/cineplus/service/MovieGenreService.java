package com.lfranco.cineplus.service;

import com.lfranco.cineplus.entity.MovieGenre;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

@Stateless
public class MovieGenreService {

    @PersistenceContext(unitName = "CineplusPU")
    private EntityManager em;

    // Guardar o actualizar género
    public void guardar(MovieGenre genre) throws IllegalArgumentException {
        if (genre.getGenreName() == null || genre.getGenreName().isBlank()) {
            throw new IllegalArgumentException("El nombre del género es obligatorio.");
        }

        // Evitar duplicados
        long count = em.createQuery(
                        "SELECT COUNT(g) FROM MovieGenre g WHERE UPPER(g.genreName) = :name", Long.class)
                .setParameter("name", genre.getGenreName().toUpperCase())
                .getSingleResult();

        if (count > 0 && genre.getMovieGenreId() == null) {
            throw new IllegalArgumentException("Ya existe un género con ese nombre.");
        }

        if (genre.getMovieGenreId() == null)
            em.persist(genre);
        else
            em.merge(genre);
    }

    public List<MovieGenre> listar() {
        return em.createQuery("SELECT g FROM MovieGenre g ORDER BY g.genreName", MovieGenre.class)
                .getResultList();
    }

    public MovieGenre buscarPorId(Long id) {
        return em.find(MovieGenre.class, id);
    }

    public void eliminar(Long id) {
        MovieGenre g = buscarPorId(id);
        if (g != null) em.remove(g);
    }
}