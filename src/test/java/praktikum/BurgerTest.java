package praktikum;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import static org.junit.Assert.*;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.lenient;


@RunWith(MockitoJUnitRunner.class)
public class BurgerTest {

    @Mock
    private Bun bun;

    @Mock
    private Ingredient ingredient1;

    @Mock
    private Ingredient ingredient2;

    private Burger burger;

    @Before
    public void setUp() {
        burger = new Burger();
    }


    @Test
    @DisplayName("Проверка: цена бургера равна удвоенной цене булочки")
    public void getPriceShouldReturnDoubleBunPrice() {
        when(bun.getPrice()).thenReturn(50f);
        burger.setBuns(bun);

        assertEquals(100f, burger.getPrice(), 0.001);
    }

    @Test
    @DisplayName("Проверка: цена бургера складывается из булочки и ингредиентов")
    public void getPriceShouldSumBunAndIngredients() {
        when(bun.getPrice()).thenReturn(50f);
        when(ingredient1.getPrice()).thenReturn(20f);
        when(ingredient2.getPrice()).thenReturn(30f);

        burger.setBuns(bun);
        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);

        assertEquals(150f, burger.getPrice(), 0.001);
    }

    @Test
    @DisplayName("Проверка: чек содержит имя булочки")
    public void getReceiptShouldContainBunName() {
        when(bun.getName()).thenReturn("black bun");
        when(bun.getPrice()).thenReturn(100f);

        burger.setBuns(bun);
        String receipt = burger.getReceipt();

        assertTrue("Чек должен содержать имя булочки", receipt.contains("black bun"));
    }

    @Test
    @DisplayName("Проверка: чек содержит тип и имя ингредиента")
    public void getReceiptShouldContainIngredientInfo() {
        when(bun.getName()).thenReturn("white bun");
        when(bun.getPrice()).thenReturn(100f);
        when(ingredient1.getType()).thenReturn(IngredientType.FILLING);
        when(ingredient1.getName()).thenReturn("cutlet");
        when(ingredient1.getPrice()).thenReturn(50f);

        burger.setBuns(bun);
        burger.addIngredient(ingredient1);
        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("filling"));
        assertTrue(receipt.contains("cutlet"));
    }

    @Test
    @DisplayName("Проверка: удаление ингредиента из бургера")
    public void removeIngredientShouldDeleteElement() {
        lenient().when(ingredient1.getName()).thenReturn("ingredient1");
        lenient().when(ingredient1.getPrice()).thenReturn(10f);
        lenient().when(ingredient2.getName()).thenReturn("ingredient2");
        lenient().when(ingredient2.getPrice()).thenReturn(20f);

        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);

        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size());
    }

    @Test
    @DisplayName("Проверка: перемещение ингредиента меняет порядок")
    public void moveIngredientShouldReorder() {
        lenient().when(ingredient1.getName()).thenReturn("ingredient1");
        lenient().when(ingredient1.getPrice()).thenReturn(10f);
        lenient().when(ingredient2.getName()).thenReturn("ingredient2");
        lenient().when(ingredient2.getPrice()).thenReturn(20f);

        burger.addIngredient(ingredient1); // индекс 0
        burger.addIngredient(ingredient2); // индекс 1
        burger.moveIngredient(1, 0);

        assertEquals(ingredient2, burger.ingredients.get(0));
        assertEquals(ingredient1, burger.ingredients.get(1));
    }

    @Test
    @DisplayName("Проверка: расчёт цены бургера для разных цен булочки")
    public void getPriceWithDifferentBunPrices() {
        float[] bunPrices = {10f, 50f, 100f, 0f, 999.99f};

        for (float bunPrice : bunPrices) {
            Burger b = new Burger();
            Bun testBun = new Bun("test", bunPrice);
            b.setBuns(testBun);

            assertEquals("Неверная цена для булочки " + bunPrice,
                    bunPrice * 2, b.getPrice(), 0.001);
        }
    }
}
