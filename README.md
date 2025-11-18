# Mastering Bean Scopes: Prototype Injection Strategies in Spring Framework

A comprehensive demonstration project showcasing **4 different strategies** for injecting prototype-scoped beans into 
singleton-scoped components in Spring Boot. This repository serves as companion code for the Medium article:
[Prototype Injection Strategies in Spring Framework](https://medium.com/@nagibinvlas/prototype-injection-strategies-in-spring-framework-6071eccf34ca).

## The Problem

When a singleton bean depends on a prototype bean, standard dependency injection doesn't work as expected. 
The prototype bean gets injected only once during singleton instantiation, defeating the purpose of prototype scope:

```java
@Component
public class Background {  // Singleton scope (default)
    private final Color color;  // Prototype scope

    @Autowired
    public Background(Color color) {
        this.color = color;  // Injected ONCE at creation time
    }

    public void changeColor() {
        // Always uses the SAME Color instance!
        System.out.println("Color: " + color.getName());
    }
}
```

## Four Solutions

This project demonstrates four strategies to solve this problem:

### 1. ApplicationContext Lookup

**Direct bean lookup from the application context at runtime.**

```java
@Component
public class Background {
    private final ApplicationContext context;

    public void changeColor() {
        Color color = context.getBean("color", Color.class);
        System.out.println("Color: " + color.getName());
    }
}
```

**Location:** `src/main/java/org/vlasnagibin/di/strategies/context/`

---

### 2. Proxying

**Two options using proxying injection:**

#### Option A: CGLIB Proxy

**Automatic proxying using CGLIB for concrete classes.**

```java
@Component
@Scope(value = "prototype", proxyMode = ScopedProxyMode.TARGET_CLASS)
public class Color {
    // Implementation
}

@Component
public class Background {
    private final Color color;  // Actually a CGLIB proxy

    public void changeColor() {
        System.out.println("Color: " + color.getName());  // New instance each time
    }
}
```

**Location:** `src/main/java/org/vlasnagibin/di/strategies/proxy/cglib/`

---

#### Option B: JDK Dynamic Proxy

**Interface-based proxying using standard Java dynamic proxies.**

```java
public interface ColorInterface {
    String getName();
}

@Component
@Scope(value = "prototype", proxyMode = ScopedProxyMode.INTERFACES)
public class Color implements ColorInterface {
    // Implementation
}

@Component
public class Background {
    private final ColorInterface color;  // JDK proxy

    public void changeColor() {
        System.out.println("Color: " + color.getName());  // New instance each time
    }
}
```

**Location:** `src/main/java/org/vlasnagibin/di/strategies/proxy/dynamicproxy/`

---

### 3. Method Injection

**Two options using method-level injection:**

#### Option A: Abstract Method Pattern

```java
@Configuration
public class ScreenConfiguration {
    @Bean
    @Scope("prototype")
    public Color color() {
        return new Color();
    }

    @Bean
    public Background background() {
        return new Background() {
            @Override
            protected Color getColor() {
                return color();  // New instance each call
            }
        };
    }
}

public abstract class Background {
    protected abstract Color getColor();

    public void changeColor() {
        System.out.println("Color: " + getColor().getName());
    }
}
```

**Location:** `src/main/java/org/vlasnagibin/di/strategies/methodinjection/`

#### Option B: @Lookup Annotation

```java
@Component
public abstract class Background {
    @Lookup("color")
    protected abstract Color getColor();

    public void changeColor() {
        System.out.println("Color: " + getColor().getName());
    }
}

@Component
@Scope("prototype")
public class Color {
    // Implementation
}
```

**Location:** `src/main/java/org/vlasnagibin/di/strategies/methodinjection/lookup/`

---

### 4. ObjectProvider

**Modern Spring approach using lazy dependency provider.**

```java
@Component
public class Background {
    private final ObjectProvider<Color> colorProvider;

    @Autowired
    public Background(ObjectProvider<Color> colorProvider) {
        this.colorProvider = colorProvider;
    }

    public void changeColor() {
        Color color = colorProvider.getObject();  // New instance each call
        System.out.println("Color: " + color.getName());
    }
}

@Component
@Scope("prototype")
public class Color {
    // Implementation
}
```

**Location:** `src/main/java/org/vlasnagibin/di/strategies/provider/`

---

## Project Structure

```
mastering-bean-scopes/
├── src/main/java/org/vlasnagibin/di/
│   ├── Application.java                    # Main entry point
│   ├── problem/                            # Demonstrates the core problem
│   │   ├── Background.java
│   │   └── Color.java
│   └── strategies/                         # 4 different solutions
│       ├── context/                        # Strategy 1: ApplicationContext
│       ├── proxy/                          # Strategy 2: Proxying
│       │   ├── cglib/                      # Strategy 2A: CGLIB Proxy
│       │   └── dynamicproxy/               # Strategy 2B: JDK Dynamic Proxy
│       ├── methodinjection/                # Strategy 3A: Abstract Method
│       │   └── lookup/                     # Strategy 3B: @Lookup
│       └── provider/                       # Strategy 4: ObjectProvider
└── src/test/java/org/vlasnagibin/di/
    └── strategies/                         # Unit tests for each strategy
```

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+ (or use included Maven Wrapper)

### Running the Application

```bash
# Using Maven Wrapper (recommended)
./mvnw spring-boot:run

# Or using installed Maven
mvn spring-boot:run
```

The application will demonstrate all strategies sequentially, showing that each strategy correctly creates new prototype instances.

### Running Tests

```bash
# Run all tests
./mvnw test

# Run specific test
./mvnw test -Dtest=BackgroundTest
```

### Building the Project

```bash
./mvnw clean package
```

## Technologies Used

- **Spring Boot** 3.5.4
- **Java** 17
- **Maven** 3.9.9
- **JUnit** 5
- **Mockito** for testing

## Related Article

For detailed explanations and best practices, read the companion article:

[Prototype Injection Strategies in Spring Framework](https://medium.com/@nagibinvlas/prototype-injection-strategies-in-spring-framework-6071eccf34ca)

## Author

**Vlas Nagibin**
Medium: [@nagibinvlas](https://medium.com/@nagibinvlas)

## License

This project is open source and available for educational purposes.

## Contributing

Feel free to open issues or submit pull requests if you find bugs or want to add improvements!

## Acknowledgments

This project demonstrates official Spring Framework patterns and best practices for managing bean scopes in real-world applications.