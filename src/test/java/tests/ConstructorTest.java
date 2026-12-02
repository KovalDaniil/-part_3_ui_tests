package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.ConstructorPage;
import pages.MainPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Переключение на вкладку 'Булки'")
    public void switchToBunsTabTest() {
        new MainPage(driver).open();
        ConstructorPage constructorPage = new ConstructorPage(driver);
        constructorPage.clickSaucesTab();
        constructorPage.clickBunsTab();
        assertEquals("Булки", constructorPage.getActiveTabText());
    }

    @Test
    @DisplayName("Переключение на вкладку 'Соусы'")
    public void switchToSaucesTabTest() {
        new MainPage(driver).open();
        ConstructorPage constructorPage = new ConstructorPage(driver);
        constructorPage.clickSaucesTab();
        assertEquals("Соусы", constructorPage.getActiveTabText());
    }

    @Test
    @DisplayName("Переключение на вкладку 'Начинки'")
    public void switchToFillingsTabTest() {
        new MainPage(driver).open();
        ConstructorPage constructorPage = new ConstructorPage(driver);
        constructorPage.clickFillingsTab();
        assertEquals("Начинки", constructorPage.getActiveTabText());
    }
}
