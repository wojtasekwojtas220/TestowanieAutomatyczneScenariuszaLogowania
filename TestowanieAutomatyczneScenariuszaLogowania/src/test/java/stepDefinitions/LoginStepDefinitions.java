package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class LoginStepDefinitions {

    private WebDriver driver;

    @Given("Użytkownik znajduje się na stronie logowania")
    public void użytkownik_znajduje_się_na_stronie_logowania() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");
    }

    @When("Wprowadza poprawną nazwę użytkownika i hasło")
    public void wprowadza_poprawną_nazwę_użytkownika_i_hasło() {
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
    }

    @When("Wprowadza poprawną nazwę użytkownika i niepoprawne hasło")
    public void wprowadza_poprawną_nazwę_użytkownika_i_niepoprawne_hasło() {
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("zlehaslo");
    }

    @When("Naciska przycisk {string}")
    public void naciska_przycisk(String btn) {
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }

    @Then("Zostaje przekierowany na stronę główną")
    public void zostaje_przekierowany_na_stronę_główną() {
        boolean success = driver.getPageSource().contains("You logged into a secure area!");
        Assert.assertTrue(success, "Nie przekierowano na stronę główną.");
    }

    @Then("Widzimy wiadomość {string}")
    public void widzimy_wiadomość(String msg) {
        boolean visible = driver.getPageSource().contains("You logged into a secure area!");
        Assert.assertTrue(visible, "Brak komunikatu powitalnego.");
        driver.quit();
    }

    @Then("Widzi komunikat {string}")
    public void widzi_komunikat(String msg) {
        boolean visible = driver.getPageSource().contains("Your password is invalid!");
        Assert.assertTrue(visible, "Brak komunikatu o błędzie.");
        driver.quit();
    }
}
