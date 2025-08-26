package org.vlasnagibin.di.strategies.methodinjection;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest
public class BackgroundTest {

    @InjectMocks
    Background background = new Background() {
        @Override
        protected Color getColor() {
            return color;
        }
    };

    @Mock
    Color color;

    @Test
    public void shouldChangeColor() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Color color = new Color();
        String expected = "Changing background color to: " + color.getName() + System.lineSeparator();

        when(this.color.getName()).thenReturn(color.getName());

        background.changeColor();
        String actual = out.toString();

        assertEquals(expected, actual);
        verify(this.color).getName();
    }
}
