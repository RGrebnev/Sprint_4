package org.example;

import org.example.pages.MainPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FaqSectionTest {
    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        //driver = new FirefoxDriver();
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/questions.csv")
    public void shouldOpenAnswer(String question, String expected) {
        driver.get("https://qa-scooter.education-services.ru/");
        MainPage mainPage = new MainPage(driver);
        String actual = mainPage.getFaqAnswer(question);
        assertEquals(expected, actual);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
