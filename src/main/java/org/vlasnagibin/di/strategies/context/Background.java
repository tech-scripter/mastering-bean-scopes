package org.vlasnagibin.di.strategies.context;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component("backgroundContext")
public class Background {

    private final ApplicationContext context;

    @Autowired
    public Background(ApplicationContext context) {
        this.context = context;
    }

    public void changeColor() {
        Color color = context.getBean("colorContext", Color.class);
        System.out.println("Changing background color to: " + color.getName());
    }
}
