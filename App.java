import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class App {
    public static void main(String[] args) throws InterruptedException {

        // Path to ChromeDriver
        System.setProperty("webdriver.chrome.driver", "D:\\Selenium project\\Seleniumproject\\src\\drivers\\chromedriver.exe");

        // Run the automation 100 times
        for (int i = 1; i <= 100; i++) {

            WebDriver driver = new ChromeDriver();
            driver.get("https://demoqa.com/automation-practice-form");
            driver.manage().window().maximize();

            // Random test data
            Random rand = new Random();
            String firstName = "Test" + rand.nextInt(1000);
            String lastName = "User" + rand.nextInt(1000);
            String email = "test" + rand.nextInt(1000) + "@example.com";
            String phone = String.valueOf(9000000000L + rand.nextInt(99999999));

            // Fill the form
            driver.findElement(By.id("firstName")).sendKeys(firstName);
            driver.findElement(By.id("lastName")).sendKeys(lastName);
            driver.findElement(By.id("userEmail")).sendKeys(email);
            driver.findElement(By.xpath("//label[text()='Male']")).click();
            driver.findElement(By.id("userNumber")).sendKeys(phone);
            driver.findElement(By.id("currentAddress")).sendKeys("Kathmandu, Nepal");

            // Submit
            driver.findElement(By.id("submit")).click();

            // Wait for confirmation
            Thread.sleep(2000);
            String confirmationText = driver.findElement(By.id("example-modal-sizes-title-lg")).getText();

            if (confirmationText.contains("Thanks for submitting the form")) {
                System.out.println("Run " + i + ": Form submitted successfully");
            } else {
                System.out.println("Run " + i + ":  Submission failed");
            }

            driver.quit();
            Thread.sleep(1000); // short delay before next run
        }
    }
}
