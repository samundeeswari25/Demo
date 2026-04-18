package Base;

import com.google.common.io.Files;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.logging.FileHandler;

public class baseClass {

    public static WebDriver driver;
    public static Alert alert;
    public static Robot robot;
    public static Select select;
    public static Actions actions;

    // open the browser
    public static void openTheBrowser() {
        driver = new ChromeDriver();
    }

    // maximize
    public static void maximize() {
        driver.manage().window().maximize();
    }

    //url
    public static void url(String url) {
        driver.get(url);
    }

    //implicity wait
    public static void implWait() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    //Explicitywait
    public static void explicityWait(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Screenshot fullpage
    public static void fullscreen(String fullpage) throws IOException {
        TakesScreenshot ss = (TakesScreenshot) driver;
        File ssc = ss.getScreenshotAs(OutputType.FILE);
        File path = new File("C:\\Users\\D E L L\\IdeaProjects\\cucumbertask\\target\\screenshot/" + fullpage + ".png");
        Files.copy(ssc, path);
    }

    // Screenshot particular element
    public static void ssusingwebelement(WebElement e, String img) throws IOException {
        File ssc = e.getScreenshotAs(OutputType.FILE);
        File path1 = new File("C:\\Users\\D E L L\\IdeaProjects\\cucumbertask\\target\\screenshot/" + img + ".png");
        Files.copy(ssc, path1);

    }

    // scroll using up and down
    public static void scrollby(int a, int b) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(" + a + "," + b + ")");
    }

    // scroll up
    public static void scrollto(int a, int b) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(" + a + "," + b + ")");
    }

    // scroll to specific element
    public static void ScrollusingForelement(WebDriver driver, By locator) {
        WebElement element = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public static void Scrollusingforclick(WebDriver driver, By locator) {
        WebElement element = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    // frameusing index
    public static void frameusingindex(int i) {
        driver.switchTo().frame(i);
    }

    //frameusing locator
    public static void frameusingloc(WebDriver driver, By locator) {
        WebElement framelo = driver.findElement(locator);
        driver.switchTo().frame(framelo);
    }

    // backtopage
    public static void backtopage() {
        driver.switchTo().defaultContent();
    }

    //alert
    public static void simplealert() {
        alert = driver.switchTo().alert();
    }

    public static void accept() {
        alert.accept();
    }

    public static void dismiss() {
        alert.dismiss();
    }

    public static void alerttext() {
        String text = alert.getText();
    }

    public static void promotalert(String text) {
        alert.sendKeys(text);
    }

    //robot
    public static void robotmethod(int enterkey) throws AWTException {
        robot = new Robot();
        robot.keyPress(enterkey);
        robot.keyRelease(enterkey);
    }

    public static void robotmouse(int x, int y, int button) {
        robot.mouseMove(x, y);
        robot.mousePress(button);
        robot.mouseRelease(button);
    }

    // Window handling
    public static void parentwindow() {
        String window = driver.getWindowHandle();
    }

    public static void allwindow() {
        Set<String> allwindows = driver.getWindowHandles();
    }

    public static void anotherwindow() {
        for (String aw : driver.getWindowHandles()) {
            driver.switchTo().window(aw);
        }
    }

    public static void childwindow() {
        String parent = driver.getWindowHandle();
        for (String child : driver.getWindowHandles()) {
            if (!child.equals(parent)) {
            }
            driver.switchTo().window(child);
        }
    }

    //dropdown
    public static void dropdown(WebDriver driver, By locator) {
        WebElement dropdown = driver.findElement(locator);
        select = new Select(dropdown);
    }

    public static void visibletext(String value) {
        select.selectByVisibleText(value);
    }

    public static void byvalue(String value) {
        select.selectByValue(value);
    }

    public static void byindex(int a) {
        select.selectByIndex(a);
    }

    // Mouse Actions
    public static void setActions(WebElement e) {
        actions = new Actions(driver);
        actions.click(e).perform();
    }

    public static void doubleclick(WebElement e) {
        actions.doubleClick(e).perform();
    }

    public static void rightclick(WebElement e) {
        actions.contextClick(e).perform();
    }

    public static void hover(WebElement e) {
        actions.moveToElement(e).perform();
    }

    public static void draganddrop(WebElement e) {
        actions.clickAndHold(e).perform();
    }

    public static void release(WebElement e) {
        actions.release(e).perform();
    }

    public static void ddalternate(WebElement e) {
        actions.clickAndHold(e).moveToElement(e).perform();
    }

    //Keyboard action
    public static void keyboardaction(String keys) {

        actions.sendKeys(keys).perform();
    }

    public static void keyupdown(String a) {

        actions.keyDown(Keys.CONTROL).sendKeys(a).keyUp(Keys.CONTROL).perform();
    }

    public static void scrolltoelement(WebElement ele) {

        actions.scrollToElement(ele).perform();
    }

    public static void scrollbyamount(int p, int q) {

        actions.scrollByAmount(p, q).perform();
    }

    //navigate
    public static void back() {
        driver.navigate().back();
    }

    //Webtable
    public static void allrows(WebDriver driver, By locator) {
        List<WebElement> rows = driver.findElements(locator);
        System.out.println("Total row:" + rows.size());
    }

    public static void allcolumns(WebDriver driver, By locator) {
        List<WebElement> cols = driver.findElements(locator);
        System.out.println("Total cols:" + cols.size());
    }

    public static void allcellsdata(WebDriver driver, By locator) {
        List<WebElement> cells = driver.findElements(locator);
        for (WebElement cell : cells) {
            System.out.println(cell.getText());
        }
    }

    public static void specificrowdata(WebDriver driver, By locator) {
        List<WebElement> row = driver.findElements(locator);
        for (WebElement data : row) {
            System.out.println(data);
        }
    }

    public static void specificcoldata(WebDriver driver, By locator) {
        List<WebElement> col = driver.findElements(locator);
        for (WebElement data : col) {
            System.out.println(data);
        }
    }

    public static void particularvalue(WebDriver driver, By locator) {
        WebElement value = driver.findElement(locator);
        System.out.println(value);

    }

    public static void quit() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();
    }

}



