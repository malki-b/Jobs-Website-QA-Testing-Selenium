package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        double sum = 0.0;
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get("https://jbh.org.il/contact-us/");
            driver.manage().window().maximize();
            WebElement name = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-name"))
            );
            name.sendKeys("chana\n");

            WebElement phone = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-field_7683b00"))
            );
            phone.sendKeys("0527185375\n");

            WebElement email = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-email"))
            );
            email.sendKeys("m@gmail.com\n");

            WebElement subject = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-field_30aacab"))
            );
            subject.sendKeys("בדיקות תוכנה\n");

            WebElement mass = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-message"))
            );
            mass.sendKeys("אני בודקת את האתר שלכם בשביל פרויקט בלימודים שלי.\n" +
                    "סליחה.... :)\n");

            Thread.sleep(200);

            driver.navigate().refresh();

            WebElement name1 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-name"))
            );
            name1.sendKeys("chana\n");

            WebElement phone1 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-field_7683b00"))
            );
            phone1.sendKeys("abc\n");

            WebElement email1 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-email"))
            );
            email1.sendKeys("m@gmail.com\n");

            WebElement subject1 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-field_30aacab"))
            );
            subject1.sendKeys("בדיקות תוכנה\n");

            WebElement mass1 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-message"))
            );
            mass1.sendKeys("אני בודקת את האתר שלכם בשביל פרויקט בלימודים שלי.\n" +
                    "סליחה.... :)\n");

            Thread.sleep(200); // חובה בטפסי AJAX

            driver.navigate().refresh();

            WebElement name2 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-name"))
            );
            name2.sendKeys("chana\n");

            WebElement phone2 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-field_7683b00"))
            );
            phone2.sendKeys("0527185375\n");

            WebElement email2 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-email"))
            );
            email2.sendKeys("m\n");

            WebElement subject2 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-field_30aacab"))
            );
            subject2.sendKeys("בדיקות תוכנה\n");

            WebElement mass2 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-message"))
            );
            mass2.sendKeys("אני בודקת את האתר שלכם בשביל פרויקט בלימודים שלי.\n" +
                    "סליחה.... :)\n");
            driver.findElement(By.cssSelector("button[type='submit']")).click();

            Thread.sleep(200); // חובה בטפסי AJAX

            driver.navigate().refresh();

            WebElement name3 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-name"))
            );
            name3.sendKeys("chana\n");

            WebElement phone3 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-field_7683b00"))
            );
            phone3.sendKeys("0527185375\n");

            WebElement email3 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-email"))
            );
            email3.sendKeys("m@gmail.com\n");

            WebElement subject3 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-field_30aacab"))
            );
            subject3.sendKeys("\n");

            WebElement mass3 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("form-field-message"))
            );
            mass3.sendKeys("אני בודקת את האתר שלכם בשביל פרויקט בלימודים שלי.\n" +
                    "סליחה.... :)\n");

            driver.findElement(By.cssSelector("button[type='submit']")).click();
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }

        finally {
            driver.quit();
        }

    }
}
