package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import io.qameta.allure.junit4.DisplayName;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class IngredientTypeTest {

    private final String ingredientTypeName;

    public IngredientTypeTest(String ingredientTypeName) {
        this.ingredientTypeName = ingredientTypeName;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"SAUCE"},
                {"FILLING"}
        });
    }

    @Test
    @DisplayName("Проверка: тип ингредиента существует в IngredientType")
    public void checkThatIngredientTypeExists() {
        assertNotNull(IngredientType.valueOf(ingredientTypeName));
    }

    @Test
    @DisplayName("Проверка: в IngredientType ровно два типа")
    public void checkThatIngredientsEqualsTwoTypes() {
        assertEquals(2, IngredientType.values().length);
    }
}