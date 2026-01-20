package com.example.starter.base;

import org.jspecify.annotations.NonNull;

import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.theme.lumo.LumoIcon;
import jakarta.inject.Inject;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

@Route("")
public class MainView extends VerticalLayout {

    public MainView() {
        addClassName("centered-content");

        add(makeIconRow("darkred", 1));
        add(makeIconRow("darkgreen", 3));
        add(makeIconRow("black", 5));
    }

    private @NonNull HorizontalLayout makeIconRow(String color, int strokeWidth)
    {
        var row = new HorizontalLayout();
        row.getStyle().setBackground("lightblue");
        row.getStyle().set("--vaadin-icon-color", color);
        row.getStyle().set("--vaadin-icon-stroke-width", "%dpx".formatted(strokeWidth));
        row.setPadding(true);
        row.add(LumoIcon.PHOTO.create());
        row.add(LumoIcon.RELOAD.create());
        row.add(VaadinIcon.PHONE.create());
        return row;
    }
}
