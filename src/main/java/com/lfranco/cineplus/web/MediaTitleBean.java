package com.lfranco.cineplus.web;

import com.lfranco.cineplus.entity.MediaTitle;
import com.lfranco.cineplus.entity.MovieGenre;
import com.lfranco.cineplus.service.MediaTitleService;
import com.lfranco.cineplus.service.MovieGenreService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class MediaTitleBean implements Serializable {

    @Inject
    private MediaTitleService titleService;

    @Inject
    private MovieGenreService genreService;

    private MediaTitle selected;
    private List<MediaTitle> lista;
    private List<MovieGenre> generosDisponibles;

    @PostConstruct
    public void init() {
        listar();
        generosDisponibles = genreService.listar();
        selected = new MediaTitle();
    }

    public void listar() {
        lista = titleService.listar();
    }

    public void nuevo() {
        selected = new MediaTitle();
    }

    public void guardar() {
        try {
            titleService.guardar(selected);
            listar();
            nuevo();
        } catch (Exception e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        }
    }

    public void eliminar(Long id) {
        titleService.eliminar(id);
        listar();
    }

    // Getters y Setters
    public List<MediaTitle> getLista() { return lista; }
    public MediaTitle getSelected() { return selected; }
    public void setSelected(MediaTitle selected) { this.selected = selected; }
    public List<MovieGenre> getGenerosDisponibles() { return generosDisponibles; }
}