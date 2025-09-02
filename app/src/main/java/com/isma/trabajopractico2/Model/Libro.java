package com.isma.trabajopractico2.Model;

import java.io.Serializable;

public class Libro implements Serializable {
    private String titulo;
    private String autor;
    private int año;
    private String genero;

    private String descripcion;
    private int imagen;

    public Libro(String titulo, String autor, int año, String genero, String descripcion, int imagen) {
        this.titulo = titulo;
        this.autor = autor;
        this.año = año;
        this.genero = genero;
        this.descripcion = descripcion;
        this.imagen = imagen;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAño() {
        return año;
    }

    public String getGenero() {
        return genero;
    }
    public int getImagen() { return imagen; }

    public String getDescripcion() { return descripcion; }

    public String toString() {
        return titulo + " - " + autor + " (" + año + ") - " + genero;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setImagen(int imagen) { this.imagen = imagen; }
}
