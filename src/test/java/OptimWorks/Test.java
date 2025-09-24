package OptimWorks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Test {
    public static void main(String[] args) {

        WebDriver driver1 = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(10));
        driver1.manage().window().maximize();

         {
            // Step 1: Navigate to application
            driver1.get("https://www.demoblaze.com");

            // Step 2: Go to Laptops category
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Laptops"))).click();

            // Step 3: Select the 3rd product (index 2)
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".card-title a")));
            List<WebElement> products = driver1.findElements(By.cssSelector(".card-title a"));
            WebElement thirdProduct = products.get(2);
            String expectedName = thirdProduct.getText();
            thirdProduct.click();

            // Step 4: Capture product details (name, price, description)
            String name = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".name"))).getText();
            String price = driver1.findElement(By.cssSelector(".price-container")).getText().replace("Price: ", "").trim();
            String description = driver1.findElement(By.id("more-information")).getText();

            System.out.println("Captured Product:");
            System.out.println("Name: " + name);
            System.out.println("Price: " + price);
            System.out.println("Description: " + description.substring(0, Math.min(100, description.length())) + "...");

            // Step 5: Add to cart
            driver1.findElement(By.linkText("Add to cart")).click();

            // Step 6: Wait for and accept alert
            wait.until(ExpectedConditions.alertIsPresent());
            driver1.switchTo().alert().accept();

            // Step 7: Navigate to cart
            wait.until(ExpectedConditions.elementToBeClickable(By.id("cartur"))).click();

            // Step 8: Verify product in cart
            wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".success")));
            WebElement cartRow = driver1.findElement(By.cssSelector(".success"));
            List<WebElement> cartData = cartRow.findElements(By.tagName("td"));

            String cartName = cartData.get(1).getText();
            String cartPrice = cartData.get(2).getText();

            if (expectedName.equals(cartName) && price.contains(cartPrice)) {
                System.out.println(" Product details match in the cart.");
            } else {
                System.out.println(" Product details do not match");
            }

            // Step 9: Delete the product from cart
            WebElement deleteLink = cartRow.findElement(By.linkText("Delete"));
            deleteLink.click();

            // Step 10: Wait until the cart row disappears (product deleted)
            wait.until(ExpectedConditions.invisibilityOf(cartRow));

            // Step 11: Verify cart is empty after deletion
            List<WebElement> cartItemsAfterDelete = driver1.findElements(By.cssSelector(".success"));
            if (cartItemsAfterDelete.isEmpty()) {
                System.out.println("Cart is empty after product removal.");
            } else {
                System.out.println(" Cart is not empty");
            }

            {
               driver1.quit(); 
            }
        }

        }
    }
          