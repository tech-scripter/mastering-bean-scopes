package org.vlasnagibin.di.strategies.proxy.cglib;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

@Component("colorCGLIB")
@Scope(value = "prototype", proxyMode = ScopedProxyMode.TARGET_CLASS)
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
