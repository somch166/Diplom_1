package praktikum;

import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class BurgerTest {

    private Burger burger;
    private Bun bunMock;
    private Ingredient firstIngredient;
    private Ingredient secondIngredient;

    @Before
    public void setUp() {
        burger = new Burger();

        bunMock = mock(Bun.class);
        when(bunMock.getName()).thenReturn("black bun");
        when(bunMock.getPrice()).thenReturn(100f);

        firstIngredient = mock(Ingredient.class);
        when(firstIngredient.getName()).thenReturn("hot sauce");
        when(firstIngredient.getType()).thenReturn(IngredientType.SAUCE);
        when(firstIngredient.getPrice()).thenReturn(100f);

        secondIngredient = mock(Ingredient.class);
        when(secondIngredient.getName()).thenReturn("cutlet");
        when(secondIngredient.getType()).thenReturn(IngredientType.FILLING);
        when(secondIngredient.getPrice()).thenReturn(200f);
    }

    @Test
    public void setBunsShouldSetBun() {
        burger.setBuns(bunMock);
        assertSame(bunMock, burger.bun);
    }

    @Test
    public void addIngredientShouldIncreaseSize() {
        burger.addIngredient(firstIngredient);
        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void addIngredientShouldStoreIngredient() {
        burger.addIngredient(firstIngredient);
        assertSame(firstIngredient, burger.ingredients.get(0));
    }

    @Test
    public void removeIngredientShouldDecreaseSize() {
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);
        burger.removeIngredient(0);
        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void removeIngredientShouldRemoveCorrectElement() {
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);
        burger.removeIngredient(0);
        assertSame(secondIngredient, burger.ingredients.get(0));
    }

    @Test
    public void moveIngredientShouldMoveForward() {
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);
        burger.moveIngredient(0, 1);
        assertEquals(Arrays.asList(secondIngredient, firstIngredient), burger.ingredients);
    }

    @Test
    public void moveIngredientShouldMoveBackward() {
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);
        burger.moveIngredient(1, 0);
        assertEquals(Arrays.asList(secondIngredient, firstIngredient), burger.ingredients);
    }

    @Test
    public void getPriceWithoutIngredientsShouldReturnDoubleBunPrice() {
        burger.setBuns(bunMock);
        assertEquals(200f, burger.getPrice(), 0.0001f);
    }

    @Test
    public void getPriceWithIngredientsShouldSumBunAndIngredients() {
        burger.setBuns(bunMock);
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);
        assertEquals(500f, burger.getPrice(), 0.0001f);
    }

    @Test
    public void getReceiptWithoutIngredientsShouldMatchExpectedFormat() {
        burger.setBuns(bunMock);
        String expected = String.format(
                "(==== %s ====)%n(==== %s ====)%n%nPrice: %f%n",
                bunMock.getName(), bunMock.getName(), burger.getPrice());
        assertEquals(expected, burger.getReceipt());
    }

    @Test
    public void getReceiptWithIngredientsShouldMatchExpectedFormat() {
        burger.setBuns(bunMock);
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);
        String expected = String.format(
                "(==== %s ====)%n= %s %s =%n= %s %s =%n(==== %s ====)%n%nPrice: %f%n",
                bunMock.getName(),
                firstIngredient.getType().toString().toLowerCase(), firstIngredient.getName(),
                secondIngredient.getType().toString().toLowerCase(), secondIngredient.getName(),
                bunMock.getName(), burger.getPrice());
        assertEquals(expected, burger.getReceipt());
    }
}