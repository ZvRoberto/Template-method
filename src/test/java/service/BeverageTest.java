package service;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.assertTrue;

public class BeverageTest {
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @Before
    public void setUp() {
        System.setOut(new PrintStream(outContent));
    }

    @After
    public void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    public void testTeaPreparation() {
        Beverage<Tea> tea = new Tea();
        tea.prepareRecipe();

        String output = outContent.toString();
        assertTrue(output.contains("Remojando la bolsita de té"));
        assertTrue(output.contains("Agregando limón al té"));
    }

    @Test
    public void testCoffeePreparation() {
        Beverage<Coffee> coffee = new Coffee();
        coffee.prepareRecipe();

        String output = outContent.toString();
        assertTrue(output.contains("Goteando café a través del filtro"));
        assertTrue(output.contains("Agregando azúcar y leche al café"));
    }
}
