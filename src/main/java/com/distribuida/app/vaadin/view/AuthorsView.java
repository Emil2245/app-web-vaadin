package com.distribuida.app.vaadin.view;

import com.distribuida.app.vaadin.layout.MainLayout;
import com.distribuida.app.vaadin.model.AuthorDto;
import com.distribuida.app.vaadin.service.AuthorService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route(value = "authors", layout = MainLayout.class)
public class AuthorsView extends VerticalLayout {

    public AuthorsView(AuthorService service) {

        Grid<AuthorDto> grid = new Grid<>(AuthorDto.class);

        Button nuevo = new Button("Nuevo Author");

        nuevo.addClickListener(e -> {

            Dialog dialog = new Dialog();

            TextField name = new TextField("Nombre");

            Button guardar = new Button("Guardar", ev -> {

                try {
                    AuthorDto author = new AuthorDto();
                    author.setName(name.getValue());

                    service.save(author);
                    grid.setItems(service.findAll());
                    dialog.close();

                } catch (Exception ex) {
                    Notification.show("Error guardando Author");
                }
            });

            dialog.add(name, guardar);
            dialog.open();
        });

        grid.setItems(service.findAll());

        grid.addComponentColumn(author -> {

            Button eliminar = new Button("Eliminar");

            eliminar.addClickListener(e -> {
                service.delete(author.getId());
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




