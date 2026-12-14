import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EcommerceCheckoutTest {

    public static void main(String[] args) throws InterruptedException {
        // 1. تشغيل المتصفح وفتح المتجر
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        // 2. تسجيل الدخول
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(1000);

        // 3. إضافة أول منتج للسلة
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        Thread.sleep(1000);

        // 4. فتح سلة المشتريات
        driver.findElement(By.className("shopping_cart_link")).click();
        Thread.sleep(1000);

        // 5. الضغط على Checkout
        driver.findElement(By.id("checkout")).click();
        Thread.sleep(1000);

        // 6. كتابة بيانات الشحن
        driver.findElement(By.id("first-name")).sendKeys("Saad-fakry-saad");
        driver.findElement(By.id("last-name")).sendKeys("Ahmed-said-abo_leila");
        driver.findElement(By.id("postal-code")).sendKeys("82511");
        driver.findElement(By.id("continue")).click();
        Thread.sleep(1000);

        
        // 6. كتابة بيانات الشحن
        driver.findElement(By.id("first-name")).sendKeys("Saad-fakry-saad");
        driver.findElement(By.id("last-name")).sendKeys("Ahmed-said-abo_leila");
        driver.findElement(By.id("postal-code")).sendKeys("82511");
        driver.findElement(By.id("continue")).click();
        Thread.sleep(1000);
        
        
        
        
        // 7. تأكيد الطلب (Finish)
        driver.findElement(By.id("finish")).click();
        Thread.sleep(1000);

        // 8. التحقق من نجاح العملية (Assertion / Verification)
        String confirmationMessage = driver.findElement(By.className("complete-header")).getText();
        
        if (confirmationMessage.equals("Thank you for your order!")) {
            System.out.println("TEST PASSED: " + confirmationMessage);
        } else {
            System.out.println("TEST FAILED!");
        }

        // 9. إغلاق المتصفح
        driver.quit();
    }
}