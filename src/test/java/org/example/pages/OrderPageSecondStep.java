package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class OrderPageSecondStep {
    private WebDriver driver;

    //поле когда привезти
    private By dateInput = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    //поле срок
    private By termSelect = By.xpath("//div[text()='* Срок аренды']");
    //блок выбора срока
    private By termOptionsBox = By.xpath("//div[starts-with(@class,'Dropdown-menu')]");
    //список вариантов срока
    private By termOptionsList = By.xpath("//div[starts-with(@class,'Dropdown-option')]");
    //поле цвет
    private By colorSelect = By.xpath("//div[starts-with(@class,'Order_Checkboxes')]");
    //кнопка заказать
    private By orderButton = By.xpath("//div[starts-with(@class,'Order_Content')]//button[text()='Заказать']");
    //окно подтверждения
    private By confirmBox = By.xpath("//div[starts-with(@class,'Order_ModalHeader') and text()='Хотите оформить заказ?']");
    //кнопка подтверждения
    private By confirmButton = By.xpath("//div[starts-with(@class,'Order_Modal')]//button[text()='Да']");
    //окно успешного заказа
    private By successBox = By.xpath("//div[starts-with(@class,'Order_ModalHeader') and text()='Заказ оформлен']");

    public OrderPageSecondStep(WebDriver driver) {
        this.driver = driver;
    }

    public void fillDateInput(String date) {
        driver.findElement(dateInput).clear();
        driver.findElement(dateInput).sendKeys(date);
        driver.findElement(dateInput).sendKeys(Keys.ENTER);
    }

    public void selectTerm(String term) {
        driver.findElement(termSelect).click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(termOptionsBox));
        List<WebElement> options = driver.findElements(termOptionsList);
        for (WebElement option : options) {
            if (option.getText().equals(term)) {
                option.click();
                break;
            }
        }
    }

    public void selectColor(String color) {
        driver.findElement(colorSelect).findElement(By.id(color)).click();
    }

    public void fillForm(String date, String term, String color) {
        fillDateInput(date);
        selectTerm(term);
        selectColor(color);
    }

    public void confirmOrder() {
        driver.findElement(orderButton).click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(confirmBox));
        driver.findElement(confirmButton).click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(successBox));
    }
}
