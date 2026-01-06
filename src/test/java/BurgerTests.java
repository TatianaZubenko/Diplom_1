import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Database;
import praktikum.Ingredient;

import java.util.List;

@RunWith(MockitoJUnitRunner.class)
public class BurgerTests {

    Burger burger;

    @Mock
    Database database;

    @Before
    public void startUp() {
        burger = new Burger();
        database = new Database();
    }

    @Test
    public void shouldSetBun(){
        List<Bun> buns = database.availableBuns();
        burger.setBuns(buns.get(0));
        Assert.assertEquals(buns.get(0), burger.bun);
    }

    @Test
    public void shouldAddIngredient() {
        List<Ingredient> ingredients = database.availableIngredients();
        burger.addIngredient(ingredients.get(3));
        Assert.assertEquals(ingredients.get(3), burger.ingredients.get(0));
    }

    @Test
    public void shouldRemoveIngredient() {
        List<Ingredient> ingredients = database.availableIngredients();
        burger.addIngredient(ingredients.get(3));
        burger.removeIngredient(0);
        Assert.assertTrue(burger.ingredients.isEmpty());
    }

    @Test
    public void shouldMoveIngredient() {
        List<Ingredient> ingredients = database.availableIngredients();
        burger.addIngredient(ingredients.get(3));
        burger.addIngredient(ingredients.get(5));
        burger.moveIngredient(0,1);
        Assert.assertEquals(ingredients.get(5), burger.ingredients.get(0));
    }

    @Test
    public void shouldGetPrice() {
        float price = 600;
        List<Bun> buns = database.availableBuns();
        List<Ingredient> ingredients = database.availableIngredients();
        burger.setBuns(buns.get(0));
        burger.addIngredient(ingredients.get(1));
        burger.addIngredient(ingredients.get(4));
        Assert.assertEquals(price, burger.getPrice(), 0);
    }

    @Test
    public void shouldGetReceipt() {
        float price = 600;
        List<Bun> buns = database.availableBuns();
        List<Ingredient> ingredients = database.availableIngredients();
        burger.setBuns(buns.get(0));
        burger.addIngredient(ingredients.get(1));
        burger.addIngredient(ingredients.get(4));
        StringBuilder receipt = new StringBuilder(String.format("(==== %s ====)%n", buns.get(0).getName()));

        for (Ingredient ingredient : burger.ingredients) {
            receipt.append(String.format("= %s %s =%n", ingredient.getType().toString().toLowerCase(),
                    ingredient.getName()));
        }

        receipt.append(String.format("(==== %s ====)%n", buns.get(0).getName()));
        receipt.append(String.format("%nPrice: %f%n", price));

        Assert.assertEquals(receipt.toString(), burger.getReceipt());
    }

}
