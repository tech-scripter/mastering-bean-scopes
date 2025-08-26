package org.vlasnagibin.di.strategies.methodinjection;

public abstract class Background {

    protected abstract Color getColor();

    public void changeColor() {
        System.out.println("Changing background color to: " + getColor().getName());
    }
}
