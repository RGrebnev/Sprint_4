package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class OrderPageFirstStep {

    private WebDriver driver;

    //поле ввода имени
    private By nameInput = By.xpath("//input[@placeholder='* Имя']");
    //поле ввода фамилии
    private By surnameInput = By.xpath("//input[@placeholder='* Фамилия']");
    //поле ввода адреса
    private By addressInput = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    //поле ввода метро
    private By metroInput = By.xpath("//input[@placeholder='* Станция метро']");
    //список вариантов выбора метро
    private By metroOptionsList = By.className("select-search__select");
    //элементы выбора метро
    private By metroOptions = By.className("select-search__option");
    //поле ввода телефона
    private By phoneInput = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    //кнопка далее
    private By nextButton = By.xpath("//div[starts-with(@class,'Order_Content')]//button[text()='Далее']");

    public OrderPageFirstStep(WebDriver driver) {
        this.driver = driver;
    }

    public void fillNameInput(String name) {
        driver.findElement(nameInput).clear();
        driver.findElement(nameInput).sendKeys(name);
    }

    public void fillSurnameInput(String surname) {
        driver.findElement(surnameInput).clear();
        driver.findElement(surnameInput).sendKeys(surname);
    }

    public void fillAddressInput(String adress) {
        driver.findElement(addressInput).clear();
        driver.findElement(addressInput).sendKeys(adress);
    }

    public void selectMetro(String metro) {
        driver.findElement(metroInput).click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(metroOptionsList));
        List<WebElement> options = driver.findElements(metroOptions);
        for (WebElement option : options) {
            if (option.getText().equals(metro)) {
                option.click();
                break;
            }
        }
    }

    public void fillPhoneInput(String phone) {
        driver.findElement(phoneInput).clear();
        driver.findElement(phoneInput).sendKeys(phone);
    }

    public void fillForm(String name, String surname, String address, String metro, String phone) {
        fillNameInput(name);
        fillSurnameInput(surname);
        fillAddressInput(address);
        selectMetro(metro);
        fillPhoneInput(phone);
    }

    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }
}