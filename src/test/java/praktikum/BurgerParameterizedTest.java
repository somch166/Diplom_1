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
    private final IngredientType type1;
    private final String name1;
    private final float price1;
    private final boolean hasSecondIngredient;
    private final IngredientType type2;
    private final String name2;
    private final float price2;
    private final float expectedPrice;

    public BurgerParameterizedTest(
            String bunName, float bunPrice,
            boolean hasFirstIngredient, IngredientType type1, String name1, float price1,
            boolean hasSecondIngredient, IngredientType type2, String name2, float price2,
            float expectedPrice
    ) {
        this.bunName = bunName;
        this.bunPrice = bunPrice;
        this.hasFirstIngredient = hasFirstIngredient;
        this.type1 = type1;
        this.name1 = name1;
        this.price1 = price1;
        this.hasSecondIngredient = hasSecondIngredient;
        this.type2 = type2;
        this.name2 = name2;
        this.price2 = price2;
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

    @Test
    public void shouldCalculatePriceAndBuildReceiptForDifferentSets() {
        Burger burger = new Burger();

        Bun bunMock = mock(Bun.class);
        when(bunMock.getName()).thenReturn(bunName);
        when(bunMock.getPrice()).thenReturn(bunPrice);
        burger.setBuns(bunMock);

        StringBuilder receiptBuilder = new StringBuilder();
        receiptBuilder.append(String.format("(==== %s ====)%n", bunName));

        if (hasFirstIngredient) {
            Ingredient ing1 = mock(Ingredient.class);
            when(ing1.getType()).thenReturn(type1);
            when(ing1.getName()).thenReturn(name1);
            when(ing1.getPrice()).thenReturn(price1);
            burger.addIngredient(ing1);

            receiptBuilder.append(String.format("= %s %s =%n", type1.toString().toLowerCase(), name1));
        }

        if (hasSecondIngredient) {
            Ingredient ing2 = mock(Ingredient.class);
            when(ing2.getType()).thenReturn(type2);
            when(ing2.getName()).thenReturn(name2);
            when(ing2.getPrice()).thenReturn(price2);
            burger.addIngredient(ing2);

            receiptBuilder.append(String.format("= %s %s =%n", type2.toString().toLowerCase(), name2));
        }

        receiptBuilder.append(String.format("(==== %s ====)%n", bunName));
        receiptBuilder.append(String.format("%nPrice: %f%n", expectedPrice));

        assertEquals(expectedPrice, burger.getPrice(), 0.0001f);
        assertEquals(receiptBuilder.toString(), burger.getReceipt());
    }
}