package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConstructorPage extends BasePage {
    private final By bunsTab = By.xpath("//div[contains(@class,'tab_tab')]/span[text()='Булки']/..");
    private final By saucesTab = By.xpath("//div[contains(@class,'tab_tab')]/span[text()='Соусы']/..");
    private final By fillingsTab = By.xpath("//div[contains(@class,'tab_tab')]/span[text()='Начинки']/..");
    private final By activeTab = By.xpath("//div[contains(@class, 'tab_tab_type_current')]");

    public ConstructorPage(WebDriver driver) {
        super(driver);
    }

    @Step("Переключиться на вкладку 'Булки'")
    public ConstructorPage clickBunsTab() {
        selectTab(bunsTab, "Булки");
        return this;
    }

    @Step("Переключиться на вкладку 'Соусы'")
    public ConstructorPage clickSaucesTab() {
        selectTab(saucesTab, "Соусы");
        return this;
    }

    @Step("Переключиться на вкладку 'Начинки'")
    public ConstructorPage clickFillingsTab() {
        selectTab(fillingsTab, "Начинки");
        return this;
    }

    @Step("Получить название активной вкладки")
    public String getActiveTabText() {
        waitForElementVisible(activeTab);
        return driver.findElement(activeTab).getText().trim();
    }

    private void selectTab(By tabLocator, String expectedText) {
        wait.until(driver -> {
            jsClick(tabLocator);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return expectedText.equals(getActiveTabText());
        });
    }
}
