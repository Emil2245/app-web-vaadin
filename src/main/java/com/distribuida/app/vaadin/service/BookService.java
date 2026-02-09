package com.distribuida.app.vaadin.service;

import com.distribuida.app.vaadin.model.BookDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class BookService {

    private final RestTemplate rest;
    private final String URL = "http://localhost:8089/books";

    public BookService(RestTemplate rest) {
        this.rest = rest;
    }

    public List<BookDto> findAll() {
        try {
            var response = rest.getForObject(URL, BookDto[].class);
            if (response == null) {
                return List.of();
            }
            return Arrays.asList(response);
        } catch (Exception e) {
            e.printStackTrace();
            throw new com.vaadin.flow.router.NotFoundException("Error al conectar con el servicio de Libros");
        }
    }

    public BookDto findByIsbn(String isbn) {
        try {
            return rest.getForObject(URL + "/" + isbn, BookDto.class);
        } catch (Exception e) {
            throw new com.vaadin.flow.router.NotFoundException("Error al buscar libro por ISBN", e);
        }
    }

    public void update(BookDto book) {
        try {
            rest.put(URL + "/" + book.getIsbn(), book);
        } catch (Exception e) {
            throw new com.vaadin.flow.router.NotFoundException("Error al actualizar libro", e);
        }
    }
}
