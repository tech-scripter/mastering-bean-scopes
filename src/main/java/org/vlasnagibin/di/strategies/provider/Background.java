package org.vlasnagibin.di.strategies.provider;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("backgroundProvider")
public class Background {

    @Qualifier("colorProvider")
    private final ObjectProvider<Color> provider;

    @Autowired
    public Background(ObjectProvider<Color> provider) {
        this.provider = provider;
    }

    public void changeColor() {
        System.out.println("Changing background color to: " + provider.getObject().getName());
    }
}
