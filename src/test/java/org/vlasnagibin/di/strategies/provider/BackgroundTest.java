package org.vlasnagibin.di.strategies.provider;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@SpringBootTest
public class BackgroundTest {

    @Mock
    private ObjectProvider<Color> provider;

    @InjectMocks
    private Background background;

    @Test
    public void shouldChangeColor() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Color color = new Color();
        when(provider.getObject()).thenReturn(color);

        background.changeColor();

        String actual = out.toString();
        String expectedOutput = "Changing background color to: " + color.getName() + System.lineSeparator();

        assertEquals(expectedOutput, actual);
        verify(provider).getObject();
    }
}
