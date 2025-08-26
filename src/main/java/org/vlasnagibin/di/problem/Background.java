package org.vlasnagibin.di.problem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("backgroundProblem")
public class Background {

    private final Color color;

    @Autowired
    public Background(Color color) {
        this.color = color;
    }

    public void changeColor() {
        System.out.println("Changing background color to: " + color.getName());
    }
}
