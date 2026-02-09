package com.distribuida.app.vaadin.views;

import com.distribuida.app.vaadin.model.BookRecDto;
import com.distribuida.app.vaadin.service.RecommendService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("recommend")
public class RecommendView extends VerticalLayout {

    public RecommendView(RecommendService service) {

        TextField title = new TextField("Título del libro");

        Grid<BookRecDto> grid = new Grid<>(BookRecDto.class);

        Button buscar = new Button("Buscar", e -> {
            grid.setItems(service.recomendar(title.getValue()));
        });

        setSizeFull();
        setPadding(true);
        setSpacing(true);

        grid.setSizeFull();

        add(title, buscar, grid);
    }
}
