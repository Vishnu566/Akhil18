
package OptimWorks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Test1 {
    public static void main(String[] args) {

        WebDriver driver1 = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(10));
        driver1.manage().window().maximize();

        {
            // Step 1: Navigate to application
            driver1.get("https://www.demoblaze.com");

            // Step 2: Go to Laptops category using XPath
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Laptops']"))).click();

            // Step 3: Select the 3rd product (index 2)
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//h4[@class='card-title']/a")));
            List<WebElement> products = driver1.findElements(By.xpath("//h4[@class='card-title']/a"));

            if (products.size() < 3) {
                System.out.println(" Less than 3 products available.");
                return;
            }

            WebElement thirdProduct = products.get(2);
            String expectedName = thirdProduct.getText();
            thirdProduct.click();

            // Step 4: Capture product details
            String name = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[@class='name']"))).getText();
            String price = driver1.findElement(By.xpath("//h3[@class='price-container']")).getText().replace("Price: ", "").trim();
            String description = driver1.findElement(By.xpath("//div[@id='more-information']")).getText();

            System.out.println("Captured Product:");
            System.out.println("Name: " + name);
            System.out.println("Price: " + price);
            System.out.println("Description: " + description.substring(0, Math.min(100, description.length())) + "...");

            // Step 5: Add to cart
            driver1.findElement(By.xpath("//a[text()='Add to cart']")).click();

            // Step 6: Wait for and accept alert
            wait.until(ExpectedConditions.alertIsPresent());
            driver1.switchTo().alert().accept();

            // Step 7: Navigate to cart
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@id='cartur']"))).click();

            // Step 8: Verify product in cart
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//tr[@class='success']")));
            WebElement cartRow = driver1.findElement(By.xpath("//tr[@class='success']"));
            List<WebElement> cartData = cartRow.findElements(By.tagName("td"));

            String cartName = cartData.get(1).getText();
            String cartPrice = cartData.get(2).getText();

            // Compare price by parsing to integers
            int productPrice = Integer.parseInt(price.replaceAll("[^0-9]", ""));
            int cartItemPrice = Integer.parseInt(cartPrice.replaceAll("[^0-9]", ""));

            if (expectedName.equals(cartName) && productPrice == cartItemPrice) {
                System.out.println("Product details match in the cart.");
            } else {
                System.out.println("Product details do not match!");
            }

            // Step 9: Delete the product from cart
            WebElement deleteLink = cartRow.findElement(By.xpath(".//a[text()='Delete']"));
            deleteLink.click();

            // Step 10: Wait until the cart row disappears
            wait.until(ExpectedConditions.invisibilityOf(cartRow));

            // Step 11: Verify cart is empty after deletion
            List<WebElement> cartItemsAfterDelete = driver1.findElements(By.xpath("//tr[@class='success']"));
            if (cartItemsAfterDelete.isEmpty()) {
                System.out.println("Cart is empty after product removal.");
            } else {
                System.out.println("Cart is not empty!");
            }

        {
           driver1.quit(); 
        }
    }

    }
}
