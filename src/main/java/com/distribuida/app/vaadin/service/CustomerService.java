package com.distribuida.app.vaadin.service;

import com.distribuida.app.vaadin.model.CustomerDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class CustomerService {

    private final RestTemplate rest;
    private final String URL = "http://localhost:8082/customers";

    public CustomerService(RestTemplate rest) {
        this.rest = rest;
    }

    public List<CustomerDto> findAll() {
        try {
            var response = rest.getForObject(URL, CustomerDto[].class);
            if (response == null) {
                return List.of();
            }
            return Arrays.asList(response);
        } catch (Exception e) {
            e.printStackTrace();
            throw new com.vaadin.flow.router.NotFoundException("Error al conectar con el servicio de Clientes");
        }
    }

    public void save(CustomerDto customer) {
        try {
            rest.postForObject(URL, customer, CustomerDto.class);
        } catch (Exception e) {
            throw new com.vaadin.flow.router.NotFoundException("Error al guardar cliente", e);
        }
    }

    public void delete(Integer id) {
        try {
            rest.delete(URL + "/" + id);
        } catch (Exception e) {
            throw new com.vaadin.flow.router.NotFoundException("Error al eliminar cliente", e);
        }
    }
}

