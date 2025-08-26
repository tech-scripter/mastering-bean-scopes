package org.vlasnagibin.di.strategies.context;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest
public class BackgroundTest {

    @Mock
    private ApplicationContext context;

    @InjectMocks
    private Background background;

    @Test
    public void shouldChangeColor() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Color color = new Color();
        String expectedOutput = "Changing background color to: " + color.getName() + System.lineSeparator();

        when(context.getBean("colorContext", Color.class)).thenReturn(color);

        background.changeColor();
        String actual = out.toString();

        assertEquals(expectedOutput, actual);
        verify(context).getBean("colorContext", Color.class);
    }
}
