package com.distribuida.app.vaadin.service;

import com.distribuida.app.vaadin.model.BookRecDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class RecommendService {

    private final RestTemplate restTemplate;

    public RecommendService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<BookRecDto> recomendar(String title) {

        String url = "http://localhost:9090/recommend?title=" + title;

        try {
            var response = restTemplate.getForObject(url, BookRecDto[].class);
            if (response == null) {
                return List.of();
            }
            return Arrays.asList(response);
        } catch (Exception e) {
            e.printStackTrace();
            throw new com.vaadin.flow.router.NotFoundException("Error al conectar con el servicio de Recomendaciones");
        }
    }
}
