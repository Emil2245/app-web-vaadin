package com.distribuida.app.vaadin.model;

public class BookRecDto {

    private String titulo;
    private String isbn;
    private String editorial;
    private String descripcion;

    public BookRecDto() {}

    public String getTitulo() { return titulo; }
    public String getIsbn() { return isbn; }
    public String getEditorial() { return editorial; }
    public String getDescripcion() { return descripcion; }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setEditorial(String editorial) { this.editorial = editorial; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
