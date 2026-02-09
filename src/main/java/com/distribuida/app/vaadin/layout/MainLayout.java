package com.distribuida.app.vaadin.layout;

import com.distribuida.app.vaadin.view.*;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.RouterLink;
import com.distribuida.app.vaadin.views.RecommendView;

public class MainLayout extends AppLayout {

    public MainLayout() {

        H1 logo = new H1("Sistema Distribuido");
        logo.getStyle().set("font-size", "var(--lumo-font-size-l)");

        addToNavbar(new DrawerToggle(), logo);

        VerticalLayout menu = new VerticalLayout(
                new RouterLink("Books", BooksView.class),
                new RouterLink("Authors", AuthorsView.class),
                new RouterLink("Customers", CustomersView.class),
                new RouterLink("Recommend", RecommendView.class)
        );

        addToDrawer(menu);
    }
}
