package com.lfranco.cineplus.web;

import com.lfranco.cineplus.entity.MovieGenre;
import com.lfranco.cineplus.service.MovieGenreService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class GenreBean implements Serializable {

    @Inject
    private MovieGenreService genreService;

    private List<MovieGenre> lista;
    private MovieGenre selected;

    @PostConstruct
    public void init() {
        listar();
        selected = new MovieGenre();
    }

    public void listar() {
        lista = genreService.listar();
    }

    public void guardar() {
        try {
            genreService.guardar(selected);
            listar();
            selected = new MovieGenre();
        } catch (Exception e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        }
    }

    public void eliminar(Long id) {
        genreService.eliminar(id);
        listar();
    }

    // Getters y Setters
    public List<MovieGenre> getLista() { return lista; }
    public MovieGenre getSelected() { return selected; }
    public void setSelected(MovieGenre selected) { this.selected = selected; }
}