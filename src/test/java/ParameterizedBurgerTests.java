import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Database;
import praktikum.Ingredient;

import java.util.List;

@RunWith(Parameterized.class)
public class ParameterizedBurgerTests {

    Burger burger;
    Database database;
    float price;
    int indexBun;
    int[] indexIngredient;

    @Before
    public void startUp() {
        burger = new Burger();
        MockitoAnnotations.initMocks(this);
        database = Mockito.spy(Database.class);
        List<Bun> buns = database.availableBuns();
        List<Ingredient> ingredients = database.availableIngredients();
        burger.setBuns(buns.get(indexBun));
        for (int index : indexIngredient) {
            burger.addIngredient(ingredients.get(index));
        }
    }

    public ParameterizedBurgerTests(int indexBun, int[] indexIngredient, float price) {
        this.price = price;
        this.indexBun = indexBun;
        this.indexIngredient = indexIngredient;
    }

    @Parameterized.Parameters()
    public static Object[][] getData() {
        return new Object[][]{
                {0, new int[] {0}, 300},
                {0, new int[] {0, 3}, 400},
                {0, new int[] {}, 200}
        };
    }

    @Test
    public void shouldGetPrice() {
        Assert.assertEquals(price, burger.getPrice(), 0);
    }

    @Test
    public void shouldGetReceipt() {

        StringBuilder receipt = new StringBuilder(String.format("(==== %s ====)%n", burger.bun.getName()));

        for (Ingredient ingredient : burger.ingredients) {
            receipt.append(String.format("= %s %s =%n", ingredient.getType().toString().toLowerCase(),
                    ingredient.getName()));
        }

        receipt.append(String.format("(==== %s ====)%n", burger.bun.getName()));
        receipt.append(String.format("%nPrice: %f%n", price));

        Assert.assertEquals(receipt.toString(), burger.getReceipt());
    }

}
