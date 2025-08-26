package org.vlasnagibin.di.strategies.proxy.dynamicproxy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("backgroundDynamicProxy")
public class Background {

    @Qualifier("colorDynamicProxy")
    private final MyInterface color;

    @Autowired
    public Background(MyInterface color) {
        this.color = color;
    }

    public void changeColor() {
        System.out.println("Changing background color to: " + color.getName());
    }
}
