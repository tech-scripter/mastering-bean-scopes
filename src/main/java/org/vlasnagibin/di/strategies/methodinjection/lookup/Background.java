package org.vlasnagibin.di.strategies.methodinjection.lookup;

import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.stereotype.Component;

@Component("backgroundLookup")
public abstract class Background {

    @Lookup("colorLookup")
    protected abstract Color getColor();

    public void changeColor() {
        System.out.println("Changing background color to: " + getColor().getName());
    }
}
