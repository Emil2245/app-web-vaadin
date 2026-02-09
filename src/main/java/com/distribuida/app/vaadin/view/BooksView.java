package com.distribuida.app.vaadin.view;

import com.distribuida.app.vaadin.layout.MainLayout;
import com.distribuida.app.vaadin.model.BookDto;
import com.distribuida.app.vaadin.service.BookService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLink;

@Route(value = "books", layout = MainLayout.class)
public class BooksView extends VerticalLayout {

    public BooksView(BookService service) {

        setSizeFull();
        setPadding(true);
        setSpacing(true);

        H2 titulo = new H2("Gestión de Libros");

        Grid<BookDto> grid = new Grid<>(BookDto.class);

        grid.setColumns("isbn", "title", "price");
        grid.setItems(service.findAll());
        grid.setSizeFull();

        add(titulo, grid);
    }
}

