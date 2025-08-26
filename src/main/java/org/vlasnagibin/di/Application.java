package org.vlasnagibin.di;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        var ctx = SpringApplication.run(Application.class, args);

        System.out.println("\n --- The Core Problem ---");
        var bg = ctx.getBean(org.vlasnagibin.di.problem.Background.class);
        loop(bg::changeColor);

        System.out.println("\n --- 1. ApplicationContext ---");
        var bgCtx = ctx.getBean(org.vlasnagibin.di.strategies.context.Background.class);
        loop(bgCtx::changeColor);

        System.out.println("\n --- 2. Proxying (CGLIB) ---");
        var bgCglib = ctx.getBean("backgroundCGLIB", org.vlasnagibin.di.strategies.proxy.cglib.Background.class);
        loop(bgCglib::changeColor);

        System.out.println("\n --- 2. Proxying (Dynamic Proxy) ---");
        var bgDynProxy = ctx.getBean("backgroundDynamicProxy", org.vlasnagibin.di.strategies.proxy.dynamicproxy.Background.class);
        loop(bgDynProxy::changeColor);

        System.out.println("\n --- 3. Method Injection ---");
        var bgAbstract = ctx.getBean(org.vlasnagibin.di.strategies.methodinjection.Background.class);
        loop(bgAbstract::changeColor);

        System.out.println("\n --- 4. ObjectProvider ---");
        var bgProvider = ctx.getBean(org.vlasnagibin.di.strategies.provider.Background.class);
        loop(bgProvider::changeColor);
    }

    public static void loop(Runnable r) {
        for (int i = 0; i < 3; i++) {
            r.run();
        }
    }
}
