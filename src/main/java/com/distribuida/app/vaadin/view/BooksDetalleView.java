package com.distribuida.app.vaadin.view;

import com.distribuida.app.vaadin.layout.MainLayout;
import com.distribuida.app.vaadin.model.BookDto;
import com.distribuida.app.vaadin.service.BookService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.BeforeEvent;
import com.vaadin.flow.router.HasUrlParameter;
import com.vaadin.flow.router.Route;

@Route(value = "books-detalle", layout = MainLayout.class)
public class BooksDetalleView extends VerticalLayout
        implements HasUrlParameter<String> {

    private TextField isbn = new TextField("ISBN");
    private TextField title = new TextField("Title");
    private NumberField price = new NumberField("Price");
    private NumberField sold = new NumberField("Sold");
    private NumberField supplied = new NumberField("Supplied");

    private final BookService service;

    public BooksDetalleView(BookService service) {

        this.service = service;

        isbn.setReadOnly(true);

        Button guardar = new Button("Guardar", e -> {

            BookDto book = new BookDto();
            book.setIsbn(isbn.getValue());
            book.setTitle(title.getValue());
            book.setPrice(price.getValue());
            book.setInventorySold(sold.getValue().intValue());
            book.setInventorySupplied(supplied.getValue().intValue());

            service.update(book);
        });

        add(isbn, title, price, sold, supplied, guardar);
    }

    @Override
    public void setParameter(BeforeEvent event, String parameter) {

        BookDto book = service.findByIsbn(parameter);

        isbn.setValue(book.getIsbn());
        title.setValue(book.getTitle());
        price.setValue(book.getPrice());
        sold.setValue(book.getInventorySold().doubleValue());
        supplied.setValue(book.getInventorySupplied().doubleValue());
    }
}

