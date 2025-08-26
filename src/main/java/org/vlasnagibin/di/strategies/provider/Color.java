package org.vlasnagibin.di.strategies.provider;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("colorProvider")
@Scope("prototype")
public class Color {

    private final String name;

    public Color() {
        String[] names = {"Red", "Green", "Blue", "Yellow", "Purple", "Grey"};
        name = names[(int) (Math.random() * names.length)];
    }

    public String getName() {
        return name;
    }
}
