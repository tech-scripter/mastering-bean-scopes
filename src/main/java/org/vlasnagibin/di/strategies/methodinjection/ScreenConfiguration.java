package org.vlasnagibin.di.strategies.methodinjection;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class ScreenConfiguration {

    @Bean("colorMethodInjection")
    @Scope("prototype")
    public Color color () {
        return new Color();
    }

    @Bean("backgroundMethodInjection")
    public Background background() {
        return new Background() {
            @Override
            protected Color getColor() {
                return color();
            }
        };
    }
}
