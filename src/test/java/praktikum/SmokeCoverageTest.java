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
    public void bunAndIngredientGettersShouldReturnValues() {
        Bun bun = new Bun("test bun", 123f);
        assertEquals("test bun", bun.getName());
        assertEquals(123f, bun.getPrice(), 0.0001f);

        Ingredient ingredient = new Ingredient(IngredientType.FILLING, "test filling", 45f);
        assertEquals(IngredientType.FILLING, ingredient.getType());
        assertEquals("test filling", ingredient.getName());
        assertEquals(45f, ingredient.getPrice(), 0.0001f);
    }

    @Test
    public void databaseShouldReturnAvailableItems() {
        Database database = new Database();
        assertFalse(database.availableBuns().isEmpty());
        assertFalse(database.availableIngredients().isEmpty());
    }
}