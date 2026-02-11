import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestWebsite {


    @Test
    public void loginWithDetails() {

        // Create an instance of ChromeDriver (launch the Chrome browser)
        WebDriver driver = new ChromeDriver();

        // Navigate to the website
        driver.get("https://ndosisimplifiedautomation.vercel.app/");

        // Maximize the browser window
        driver.manage().window().maximize();

        //
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[2]")).click();

        // Enter text into the field identified by the login email
        driver.findElement(By.id("login-email")).sendKeys("Okuhle@gmali.com");

        // Enter text into the field identified by the login email
        driver.findElement(By.id("login-password")).sendKeys("@12345678");

        // click on the login button to submit the credentials
        driver.findElement(By.id("login-submit")).click();

        // close the browsers
        driver.close();
    }
}
