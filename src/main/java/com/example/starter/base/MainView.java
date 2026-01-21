package com.example.starter.base;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.html.NativeLabel;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.dom.Style;
import com.vaadin.flow.router.Route;
import dev.bannmann.lucide.vaadin.LucideIcon;

@Route("")
public class MainView extends VerticalLayout {

    public MainView() {
        getStyle().setMargin("0 auto")
            .setMaxWidth("500px")
            .setAlignItems(Style.AlignItems.STRETCH);

        var columns = new HorizontalLayout();
        columns.setSpacing(true);
        columns.add(makeColumn("--vaadin-icon-color", "--vaadin-icon-stroke-width"));
        columns.add(makeColumn("color", "stroke-width"));
        add(columns);
    }

    private Component makeColumn(String colorProperty, String strokeProperty)
    {
        var result = new VerticalLayout();
        result.setAlignItems(Alignment.STRETCH);

        var label = new NativeLabel(strokeProperty + " & " + colorProperty);
        label.getStyle().setTextAlign(Style.TextAlign.CENTER).setHeight("3em");
        result.add(label);

        result.add(makeIconRow(colorProperty, "darkred", strokeProperty, "1px"));
        result.add(makeIconRow(colorProperty, "darkgreen", strokeProperty, "1.5px"));
        result.add(makeIconRow(colorProperty, "darkblue", strokeProperty, "2px"));
        return result;
    }

    private HorizontalLayout makeIconRow(String colorProperty, String colorValue, String strokeProperty, String strokeValue)
    {
        var row = new HorizontalLayout();
        row.setPadding(true);
        row.setJustifyContentMode(JustifyContentMode.BETWEEN);

        row.getStyle()
            .setBackground("lightgray")
            .set(colorProperty, colorValue);
        row.getStyle()
            .set(strokeProperty, strokeValue);

        row.add(new NativeLabel(strokeValue));

        var icons = new HorizontalLayout();
        icons.add(LucideIcon.BOOK_HEADPHONES.create());
        icons.add(LucideIcon.CASSETTE_TAPE.create());
        icons.add(LucideIcon.APERTURE.create());

        row.add(icons);
        return row;
    }
}
