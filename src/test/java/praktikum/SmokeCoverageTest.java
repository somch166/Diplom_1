package praktikum;

import org.junit.Test;

import static org.junit.Assert.*;

public class SmokeCoverageTest {

    @Test
    public void constructorShouldBeCovered() {
        new Praktikum();
    }

    @Test
    public void mainShouldRunWithoutExceptions() {
        Praktikum.main(new String[]{});
    }

    @Test
    public void bunNameShouldBeReturned() {
        assertEquals("test bun", new Bun("test bun", 123f).getName());
    }

    @Test
    public void bunPriceShouldBeReturned() {
        assertEquals(123f, new Bun("test bun", 123f).getPrice(), 0.0001f);
    }

    @Test
    public void ingredientTypeShouldBeReturned() {
        assertEquals(IngredientType.FILLING,
                new Ingredient(IngredientType.FILLING, "test filling", 45f).getType());
    }

    @Test
    public void ingredientNameShouldBeReturned() {
        assertEquals("test filling",
                new Ingredient(IngredientType.FILLING, "test filling", 45f).getName());
    }

    @Test
    public void ingredientPriceShouldBeReturned() {
        assertEquals(45f,
                new Ingredient(IngredientType.FILLING, "test filling", 45f).getPrice(), 0.0001f);
    }

    @Test
    public void databaseShouldReturnBuns() {
        assertFalse(new Database().availableBuns().isEmpty());
    }

    @Test
    public void databaseShouldReturnIngredients() {
        assertFalse(new Database().availableIngredients().isEmpty());
    }
}