package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@RunWith(Parameterized.class)
public class BurgerParameterizedTest {

    private final String bunName;
    private final float bunPrice;
    private final boolean hasFirstIngredient;
    private final IngredientType firstIngredientType;
    private final String firstIngredientName;
    private final float firstIngredientPrice;
    private final boolean hasSecondIngredient;
    private final IngredientType secondIngredientType;
    private final String secondIngredientName;
    private final float secondIngredientPrice;
    private final float expectedPrice;

    public BurgerParameterizedTest(
            String bunName, float bunPrice,
            boolean hasFirstIngredient, IngredientType firstIngredientType,
            String firstIngredientName, float firstIngredientPrice,
            boolean hasSecondIngredient, IngredientType secondIngredientType,
            String secondIngredientName, float secondIngredientPrice,
            float expectedPrice
    ) {
        this.bunName = bunName;
        this.bunPrice = bunPrice;
        this.hasFirstIngredient = hasFirstIngredient;
        this.firstIngredientType = firstIngredientType;
        this.firstIngredientName = firstIngredientName;
        this.firstIngredientPrice = firstIngredientPrice;
        this.hasSecondIngredient = hasSecondIngredient;
        this.secondIngredientType = secondIngredientType;
        this.secondIngredientName = secondIngredientName;
        this.secondIngredientPrice = secondIngredientPrice;
        this.expectedPrice = expectedPrice;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"black bun", 100f, false, null, null, 0f, false, null, null, 0f, 200f},
                {"white bun", 200f, true, IngredientType.SAUCE, "hot sauce", 100f, false, null, null, 0f, 500f},
                {"red bun", 300f, true, IngredientType.SAUCE, "sour cream", 200f, true, IngredientType.FILLING, "cutlet", 100f, 900f}
        });
    }

    private Burger buildBurger() {
        Burger burger = new Burger();
        Bun bunMock = mock(Bun.class);
        when(bunMock.getName()).thenReturn(bunName);
        when(bunMock.getPrice()).thenReturn(bunPrice);
        burger.setBuns(bunMock);

        if (hasFirstIngredient) {
            Ingredient ingredient = mock(Ingredient.class);
            when(ingredient.getType()).thenReturn(firstIngredientType);
            when(ingredient.getName()).thenReturn(firstIngredientName);
            when(ingredient.getPrice()).thenReturn(firstIngredientPrice);
            burger.addIngredient(ingredient);
        }
        if (hasSecondIngredient) {
            Ingredient ingredient = mock(Ingredient.class);
            when(ingredient.getType()).thenReturn(secondIngredientType);
            when(ingredient.getName()).thenReturn(secondIngredientName);
            when(ingredient.getPrice()).thenReturn(secondIngredientPrice);
            burger.addIngredient(ingredient);
        }
        return burger;
    }

    private String buildExpectedReceipt() {
        StringBuilder receiptBuilder = new StringBuilder();
        receiptBuilder.append(String.format("(==== %s ====)%n", bunName));
        if (hasFirstIngredient) {
            receiptBuilder.append(String.format("= %s %s =%n",
                    firstIngredientType.toString().toLowerCase(), firstIngredientName));
        }
        if (hasSecondIngredient) {
            receiptBuilder.append(String.format("= %s %s =%n",
                    secondIngredientType.toString().toLowerCase(), secondIngredientName));
        }
        receiptBuilder.append(String.format("(==== %s ====)%n", bunName));
        receiptBuilder.append(String.format("%nPrice: %f%n", expectedPrice));
        return receiptBuilder.toString();
    }

    @Test
    public void shouldCalculatePriceForDifferentSets() {
        assertEquals(expectedPrice, buildBurger().getPrice(), 0.0001f);
    }

    @Test
    public void shouldBuildReceiptForDifferentSets() {
        assertEquals(buildExpectedReceipt(), buildBurger().getReceipt());
    }
}