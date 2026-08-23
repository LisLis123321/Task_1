package praktikum;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class IngredientTest {

    Ingredient ingredient;

    private final IngredientType type;
    private final String name;
    private final float price;

    public IngredientTest(IngredientType type, String name, float price) {
        this.type = type;
        this.name = name;
        this.price = price;
        this.ingredient = new Ingredient(type, name, price);
    }

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {IngredientType.SAUCE, "hot sauce", 100f},
                {IngredientType.SAUCE, "sour cream", 200f},
                {IngredientType.SAUCE, "chili sauce", 300f},
                {IngredientType.FILLING,"cutlet", 100f},
                {IngredientType.FILLING, "dinosaur", 200f},
                {IngredientType.FILLING, "sausage", 300f}
        });
    }

    @Test
    @DisplayName("Проверка имени ингредиента")
    public void checkIngredientName() {
        assertEquals(name, ingredient.getName());
    }

    @Test
    @DisplayName("Проверка цены ингредиента")
    public void checkIngredientPrice() {
        assertEquals(price, ingredient.getPrice(), 0.001);
    }

    @Test
    @DisplayName("Проверка типа ингредиента")
    public void checkIngredientType() {
        assertEquals(type, ingredient.getType());
    }
}