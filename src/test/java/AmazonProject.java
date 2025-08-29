import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AmazonProject {
    public static void main(String arg[]) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("http://www.amazon.in");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(45));

        driver.manage().window().maximize();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='nav-link-accountList']//child::a[@class='nav-a nav-a-2   nav-progressive-attribute']")));
        WebElement click_signup = driver.findElement(By.xpath("//div[@id='nav-link-accountList']//child::a[@class='nav-a nav-a-2   nav-progressive-attribute']"));
        click_signup.click();
        By loginEmd =By.xpath("//input[@id='ap_email_login']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginEmd));
        WebElement emailId = driver.findElement(loginEmd);
        emailId.sendKeys("email");/** change it*/
        By signIn = By.xpath("//input[@class='a-button-input']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(signIn));
        WebElement clickElement = driver.findElement(signIn);
        clickElement.click();

        //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        By pswwd= By.xpath("//input[@id='ap_password']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(pswwd));
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(pswwd));
        passwordField.sendKeys("password");//changeit
        WebElement clickSignin = driver.findElement(By.id("signInSubmit"));
        clickSignin.click();
        By srchfield =By.xpath("(//input[@id='twotabsearchtextbox'])");
        wait.until(ExpectedConditions.visibilityOfElementLocated(srchfield));
        WebElement Searchbox =driver.findElement(srchfield);
        Searchbox.click();
        Searchbox.sendKeys("Shirt");
        By scEnt= By.xpath("//input[@id='nav-search-submit-button']");
        Thread.sleep(4000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(scEnt));
        WebElement clickSearchbtn = driver.findElement(scEnt);
        clickSearchbtn.click();
        By rsl = By.xpath("//div[@class='puis-card-container s-card-container s-overflow-hidden aok-relative puis-expand-height puis-include-content-margin puis puis-v16palllywgkg02po4fvykhn6h3 s-latency-cf-section puis-card-border']");//div[@role='listitem']");//div[@role='listitem']//child::div[@data-cy='title-recipe']

        wait.until(ExpectedConditions.visibilityOfElementLocated(rsl));
        List<WebElement> results = driver.findElements(rsl);
        int i=0;
        for (WebElement element : results) {
        }

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)"); // Scroll down by 500 pixels
        Thread.sleep(1000);
        WebElement target = results.get(1);
        target.click();

        By atc=By.xpath("//input[@id='add-to-cart-button']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(atc));
        WebElement AddToCart= driver.findElement(atc);
        AddToCart.click();
        By ptb = By.xpath("//input[@name='proceedToRetailCheckout']");//|@data-feature-id='proceed-to-checkout-action'
        wait.until(ExpectedConditions.visibilityOfElementLocated(ptb));
        WebElement ProceedToBuy = driver.findElement(ptb);
        ProceedToBuy.click();

        By home=By.xpath("//a[@id='nav-logo-sprites']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(home));
        WebElement clkHome = driver.findElement(home);
        clkHome.click();

        By acnl = By.xpath("//a[@class='nav-a nav-a-2 nav-truncate   nav-progressive-attribute']");
        By ls = By.xpath("//h2[contains(text(),'Login & security')]");
        By eName = By.xpath("//span[@id='NAME_BUTTON']");
        By nameField = By.xpath("//input[@id='ap_customer_name']");
        By saveB = By.xpath("//input[@id='cnep_1C_submit_button']");
        By validation = By.xpath("//div[@id='SUCCESS_MESSAGES']//child::div[@class='a-alert-content']");

        wait.until(ExpectedConditions.visibilityOfElementLocated(acnl));
        WebElement Account= driver.findElement(acnl);
        Account.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(ls));
        WebElement logNsecurity= driver.findElement(ls);
        logNsecurity.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(eName));
        WebElement EditName= driver.findElement(eName);
        EditName.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField));
        WebElement nameF = driver.findElement(nameField);
        nameF.click();
        nameF.clear();
        nameF = driver.findElement(nameField);
        nameF.sendKeys("User 1");

        wait.until(ExpectedConditions.visibilityOfElementLocated(saveB));
        WebElement clicksave= driver.findElement(saveB);
        clicksave.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(validation));
        WebElement validate= driver.findElement(validation);
        String str = validate.getText();
        System.out.println("\nMessage:"+str);

        driver.quit();

    }
}