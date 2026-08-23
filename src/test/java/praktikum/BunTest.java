package praktikum;

import io.qameta.allure.Step;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.*;
import static org.junit.runners.Parameterized.*;

import java.util.Arrays;
import java.util.Collection;


@RunWith(Parameterized.class)
public class BunTest {

    private final String name;
    private final float price;
    private final Bun bun;
    private static final float DELTA = 0.001f;

    public BunTest(String name, float price) {
        this.name = name;
        this.price = price;
        this.bun = new Bun(name, price);
    }

    @Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"black bun", 100f},
                {"white bun", 200f},
                {"red bun", 300f}
        });
    }

    @Test
    @Step("Проверка имени булочки")
    public void checkBunName() {
        assertEquals(name, bun.getName());
    }

    @Test
    @Step("Проверка цены булочки")
    public void checkBunPrice() {
        assertEquals(price, bun.getPrice(), DELTA);
    }
}