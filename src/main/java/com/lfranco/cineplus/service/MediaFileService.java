package com.lfranco.cineplus.service;

import com.lfranco.cineplus.entity.FileType;
import com.lfranco.cineplus.entity.MediaFile;
import com.lfranco.cineplus.entity.MediaTitle;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

@Stateless
public class MediaFileService {

    @PersistenceContext(unitName = "CineplusPU")
    private EntityManager em;

    // Guardar archivo multimedia (sin Azure aún)
    public void guardar(MediaFile file) {
        validarArchivo(file);

        // Solo un póster activo por título
        if (file.getFileType() == FileType.POSTER) {
            Long count = em.createQuery("""
                SELECT COUNT(f) FROM MediaFile f
                WHERE f.mediaTitle = :title AND f.fileType = :type AND f.active = true
            """, Long.class)
                    .setParameter("title", file.getMediaTitle())
                    .setParameter("type", FileType.POSTER)
                    .getSingleResult();

            if (count > 0 && file.getMediaFileId() == null) {
                throw new IllegalArgumentException("Ya existe un póster activo para este título.");
            }
        }

        if (file.getMediaFileId() == null)
            em.persist(file);
        else
            em.merge(file);
    }

    // Validaciones de tipo y tamaño (solo reglas lógicas)
    private void validarArchivo(MediaFile file) {
        if (file.getFileType() == null)
            throw new IllegalArgumentException("Debe especificar el tipo de archivo.");

        if (file.getContentType() != null) {
            String ct = file.getContentType().toLowerCase();
            if (file.getFileType() == FileType.POSTER && !(ct.equals("image/jpeg") || ct.equals("image/png"))) {
                throw new IllegalArgumentException("El póster debe ser JPG o PNG.");
            }
            if (file.getFileType() == FileType.TECHNICAL_SHEET && !ct.equals("application/pdf")) {
                throw new IllegalArgumentException("La ficha técnica debe ser PDF.");
            }
        }

        if (file.getSizeBytes() != null) {
            if (file.getFileType() == FileType.POSTER && file.getSizeBytes() > 2_000_000L)
                throw new IllegalArgumentException("El póster no debe exceder 2 MB.");
            if (file.getFileType() == FileType.TECHNICAL_SHEET && file.getSizeBytes() > 5_000_000L)
                throw new IllegalArgumentException("La ficha técnica no debe exceder 5 MB.");
        }
    }

    // Listar archivos por título
    public List<MediaFile> listarPorTitulo(MediaTitle title) {
        return em.createQuery("SELECT f FROM MediaFile f WHERE f.mediaTitle = :title", MediaFile.class)
                .setParameter("title", title)
                .getResultList();
    }

    public void eliminar(Long id) {
        MediaFile f = em.find(MediaFile.class, id);
        if (f != null) em.remove(f);
    }
}