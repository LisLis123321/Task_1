package praktikum;

import org.junit.Test;
import io.qameta.allure.Step;
import static org.junit.Assert.*;

public class IngredientTypeTest {

    @Test
    @Step("Проверка: в IngredientType ровно два типа")
    public void checkThatIngredientsEqualsTwoTypes(){
        assertEquals(2, IngredientType.values().length);
    }

    @Test
    @Step("Проверка: тип SAUCE существует в IngredientType")
    public void checkThatSAUCEIsInIngredient() {
        assertNotNull(IngredientType.valueOf("SAUCE"));
    }

    @Test
    @Step("Проверка: тип FILLING существует в IngredientType")
    public void checkThatFILLINGIsInIngredient() {
        assertNotNull(IngredientType.valueOf("FILLING"));
    }


}