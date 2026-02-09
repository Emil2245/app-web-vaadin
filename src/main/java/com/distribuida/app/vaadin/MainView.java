package com.distribuida.app.vaadin;

import com.distribuida.app.vaadin.view.BooksView;
import com.distribuida.app.vaadin.view.CustomersView;
import com.distribuida.app.vaadin.views.RecommendView;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.RouterLink;
import com.vaadin.flow.router.Route;

@Route("")
public class MainView extends AppLayout {

    public MainView() {

        H1 title = new H1("Sistema de Libros");

        Tabs tabs = new Tabs(
                createTab("Books", BooksView.class),
                createTab("Customers", CustomersView.class),
                createTab("Recommend", RecommendView.class)
        );

        addToNavbar(title, tabs);
    }

    private Tab createTab(String text, Class<? extends Component> view) {

        RouterLink link = new RouterLink(text, view);

        return new Tab(link);
    }

}
