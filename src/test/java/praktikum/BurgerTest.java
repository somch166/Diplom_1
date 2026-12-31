package praktikum;

import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class BurgerTest {

    private Burger burger;
    private Bun bunMock;
    private Ingredient ingredientMock1;
    private Ingredient ingredientMock2;

    @Before
    public void setUp() {
        burger = new Burger();

        bunMock = mock(Bun.class);
        when(bunMock.getName()).thenReturn("black bun");
        when(bunMock.getPrice()).thenReturn(100f);

        ingredientMock1 = mock(Ingredient.class);
        when(ingredientMock1.getName()).thenReturn("hot sauce");
        when(ingredientMock1.getType()).thenReturn(IngredientType.SAUCE);
        when(ingredientMock1.getPrice()).thenReturn(100f);

        ingredientMock2 = mock(Ingredient.class);
        when(ingredientMock2.getName()).thenReturn("cutlet");
        when(ingredientMock2.getType()).thenReturn(IngredientType.FILLING);
        when(ingredientMock2.getPrice()).thenReturn(200f);
    }

    @Test
    public void setBunsShouldSetBun() {
        burger.setBuns(bunMock);
        assertSame(bunMock, burger.bun);
    }

    @Test
    public void addIngredientShouldAddToList() {
        burger.addIngredient(ingredientMock1);
        assertEquals(1, burger.ingredients.size());
        assertSame(ingredientMock1, burger.ingredients.get(0));
    }

    @Test
    public void removeIngredientShouldRemoveByIndex() {
        burger.addIngredient(ingredientMock1);
        burger.addIngredient(ingredientMock2);

        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size());
        assertSame(ingredientMock2, burger.ingredients.get(0));
    }

    @Test
    public void moveIngredientShouldMoveForward() {
        burger.addIngredient(ingredientMock1);
        burger.addIngredient(ingredientMock2);

        burger.moveIngredient(0, 1);

        assertEquals(Arrays.asList(ingredientMock2, ingredientMock1), burger.ingredients);
    }

    @Test
    public void moveIngredientShouldMoveBackward() {
        burger.addIngredient(ingredientMock1);
        burger.addIngredient(ingredientMock2);

        burger.moveIngredient(1, 0);

        assertEquals(Arrays.asList(ingredientMock2, ingredientMock1), burger.ingredients);
    }

    @Test
    public void getPriceWithoutIngredientsShouldReturnDoubleBunPrice() {
        burger.setBuns(bunMock);

        assertEquals(200f, burger.getPrice(), 0.0001f);
    }

    @Test
    public void getPriceWithIngredientsShouldSumBunAndIngredients() {
        burger.setBuns(bunMock);
        burger.addIngredient(ingredientMock1);
        burger.addIngredient(ingredientMock2);

        assertEquals(500f, burger.getPrice(), 0.0001f);
    }

    @Test
    public void getReceiptWithoutIngredientsShouldMatchExpectedFormat() {
        burger.setBuns(bunMock);

        String expected = String.format(
                "(==== %s ====)%n" +
                        "(==== %s ====)%n" +
                        "%nPrice: %f%n",
                bunMock.getName(), bunMock.getName(), burger.getPrice()
        );

        assertEquals(expected, burger.getReceipt());
    }

    @Test
    public void getReceiptWithIngredientsShouldMatchExpectedFormat() {
        burger.setBuns(bunMock);
        burger.addIngredient(ingredientMock1);
        burger.addIngredient(ingredientMock2);

        String expected = String.format(
                "(==== %s ====)%n" +
                        "= %s %s =%n" +
                        "= %s %s =%n" +
                        "(==== %s ====)%n" +
                        "%nPrice: %f%n",
                bunMock.getName(),
                ingredientMock1.getType().toString().toLowerCase(), ingredientMock1.getName(),
                ingredientMock2.getType().toString().toLowerCase(), ingredientMock2.getName(),
                bunMock.getName(),
                burger.getPrice()
        );

        assertEquals(expected, burger.getReceipt());
    }
}