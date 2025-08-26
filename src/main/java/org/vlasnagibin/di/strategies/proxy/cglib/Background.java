package org.vlasnagibin.di.strategies.proxy.cglib;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("backgroundCGLIB")
public class Background {

    @Qualifier("colorCGLIB")
    private final Color color;

    @Autowired
    public Background(Color color) {
        this.color = color;
    }

    public void changeColor() {
        System.out.println("Changing background color to: " + color.getName());
    }
}
