package com.distribuida.app.vaadin.service;

import com.distribuida.app.vaadin.model.AuthorDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class AuthorService {

    private final RestTemplate restTemplate;
    private final String URL = "http://localhost:8070/authors";

    public AuthorService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<AuthorDto> findAll() {
        try {
            var response = restTemplate.getForObject(URL, AuthorDto[].class);
            if (response == null) {
                return List.of();
            }
            return Arrays.asList(response);
        } catch (Exception e) {
            e.printStackTrace();
            throw new com.vaadin.flow.router.NotFoundException("Error al conectar con el servicio de Autores");
        }
    }

    public void save(AuthorDto dto) {
        try {
            restTemplate.postForObject(URL, dto, AuthorDto.class);
        } catch (Exception e) {
            throw new com.vaadin.flow.router.NotFoundException("Error al guardar Autor", e);
        }
    }

    public void delete(Integer id) {
        try {
            restTemplate.delete(URL + "/" + id);
        } catch (Exception e) {
            throw new com.vaadin.flow.router.NotFoundException("Error al eliminar Autor", e);
        }
    }
}


