package org.vlasnagibin.di.strategies.proxy.dynamicproxy;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

@Component("colorDynamicProxy")
@Scope(value = "prototype", proxyMode = ScopedProxyMode.INTERFACES)
public class Color implements MyInterface {

    private final String name;

    public Color() {
        String[] names = {"Red", "Green", "Blue", "Yellow", "Purple", "Grey"};
        name = names[(int) (Math.random() * names.length)];
    }

    public String getName() {
        return name;
    }
}
