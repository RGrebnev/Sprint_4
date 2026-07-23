package org.example;

import org.example.pages.MainPage;
import org.example.pages.OrderPageFirstStep;
import org.example.pages.OrderPageSecondStep;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class OrderTest {
    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        //driver = new FirefoxDriver();
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/orderData.csv")
    public void testOrder(String button, String name, String surname, String address, String metro, String phone, String date, String term, String color) {
        driver.get("https://qa-scooter.education-services.ru/");
        MainPage mainPage = new MainPage(driver);
        mainPage.clickOrderButton(button);
        OrderPageFirstStep orderPageFirstStep = new OrderPageFirstStep(driver);
        orderPageFirstStep.fillForm(name, surname, address, metro, phone);
        orderPageFirstStep.clickNextButton();
        OrderPageSecondStep orderPageSecondStep = new OrderPageSecondStep(driver);
        orderPageSecondStep.fillForm(date, term, color);
        orderPageSecondStep.confirmOrder();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
