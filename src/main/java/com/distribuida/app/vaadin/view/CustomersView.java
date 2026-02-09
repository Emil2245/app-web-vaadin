package com.distribuida.app.vaadin.view;

import com.distribuida.app.vaadin.layout.MainLayout;
import com.distribuida.app.vaadin.model.CustomerDto;
import com.distribuida.app.vaadin.service.CustomerService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route(value = "customers", layout = MainLayout.class)
public class CustomersView extends VerticalLayout {

    public CustomersView(CustomerService service) {

        Grid<CustomerDto> grid = new Grid<>(CustomerDto.class);

        Button nuevo = new Button("Nuevo Customer");

        nuevo.addClickListener(e -> {

            Dialog dialog = new Dialog();

            TextField name = new TextField("Nombre");

            Button guardar = new Button("Guardar", ev -> {

                CustomerDto c = new CustomerDto();
                c.setName(name.getValue());

                service.save(c);
                grid.setItems(service.findAll());
                dialog.close();
            });

            dialog.add(name, guardar);
            dialog.open();
        });

        grid.setItems(service.findAll());

        grid.addComponentColumn(c -> {

            Button eliminar = new Button("Eliminar");

            eliminar.addClickListener(e -> {
                service.delete(c.getId());
                grid.setItems(service.findAll());
            });

            return eliminar;
        });

        grid.setSizeFull();
        setPadding(true);
        setSpacing(true);

        add(nuevo, grid);
    }
}


