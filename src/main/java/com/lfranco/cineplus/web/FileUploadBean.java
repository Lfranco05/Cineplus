package com.lfranco.cineplus.web;

import com.lfranco.cineplus.entity.FileType;
import com.lfranco.cineplus.entity.MediaFile;
import com.lfranco.cineplus.entity.MediaTitle;
import com.lfranco.cineplus.service.MediaFileService;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.model.file.UploadedFile;

import java.io.Serializable;

@Named
@ViewScoped
public class FileUploadBean implements Serializable {

    @Inject
    private MediaFileService fileService;

    private MediaTitle currentTitle;
    private UploadedFile archivo;
    private FileType tipo;

    public void subirArchivo() {
        try {
            if (archivo != null) {
                MediaFile file = new MediaFile();
                file.setMediaTitle(currentTitle);
                file.setFileType(tipo);
                file.setBlobUrl("/fake/path/" + archivo.getFileName()); // temporal
                file.setContentType(archivo.getContentType());
                file.setSizeBytes(archivo.getSize());
                file.setUploadedBy("admin");
                fileService.guardar(file);
                System.out.println("Archivo subido exitosamente (simulado).");
            }
        } catch (Exception e) {
            System.out.println("⚠️ Error al subir archivo: " + e.getMessage());
        }
    }

    // Getters y Setters
    public UploadedFile getArchivo() { return archivo; }
    public void setArchivo(UploadedFile archivo) { this.archivo = archivo; }
    public FileType getTipo() { return tipo; }
    public void setTipo(FileType tipo) { this.tipo = tipo; }
    public MediaTitle getCurrentTitle() { return currentTitle; }
    public void setCurrentTitle(MediaTitle currentTitle) { this.currentTitle = currentTitle; }
}