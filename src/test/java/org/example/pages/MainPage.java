package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private WebDriver driver;

    //кнопка принять куки
    private By applyCookie = By.id("rcc-confirm-button");
    // блок вопросов о важном
    private By homeFaq = By.xpath(".//div[starts-with(@class, 'Home_FAQ')]");
    //кнопка "заказать" в хэдере
    private By orderButtonHeader = By.xpath(".//div[starts-with(@class, 'Header_Nav')]/button[text()='Заказать']");
    //кнопка "заказать" в блоке home
    private By orderButtonHome = By.xpath(".//div[starts-with(@class, 'Home_FinishButton')]/button[text()='Заказать']");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        clickApplyCookie();
    }

    public void clickApplyCookie() {
        try {
            WebElement button = driver.findElement(applyCookie);
            if (button.isDisplayed()) {
                button.click();
            }
        } catch (org.openqa.selenium.NoSuchElementException e) {
            System.out.println("Кнопка кук не найдена.");
        }
    }

    public String getFaqAnswer(String question) {
        WebElement questionElement = driver.findElement(homeFaq)
                .findElement(By.xpath("//div[text() ='" + question + "']"));
        WebElement element = driver.findElement(By.id("root"));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", questionElement);
        questionElement.click();
        String answerId = questionElement.getAttribute("aria-controls");
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.id(answerId)));
        return driver.findElement(By.id(answerId)).getText();
    }

    public void clickOrderButtonHeader() {
        driver.findElement(orderButtonHeader).click();
    }

    public void clickOrderButtonHome() {
        driver.findElement(orderButtonHome).click();
    }

    public void clickOrderButton(String button) {
        if (button.equals("header")) {
            System.out.println("Заказ через кнопку в хэдере");
            clickOrderButtonHeader();
        }
        else if (button.equals("home")) {
            System.out.println("Заказ через кнопку на странице");
            clickOrderButtonHome();
        }
    }

}
