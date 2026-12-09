package org.BasicsOfTestng;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PortfolioTest {

WebDriver driver;

@BeforeMethod
public void setUp() {
driver = new ChromeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
driver.get("https://nikhl098.github.io/");
}

@Test
public void titleTest() {
String title = driver.getTitle();
System.out.println("Title: " + title);
Assert.assertTrue(title.contains("Nikhil Pratap Singh"));
Assert.assertTrue(title.contains("QA"));
}

@Test
public void heroHeadingTest() {
WebElement h1 = driver.findElement(By.cssSelector("#home h1"));
String text = h1.getAttribute("textContent");
System.out.println("H1: " + text);
Assert.assertTrue(text.contains("QA Tester"));
}

@Test
public void navLinksTest() {
List<WebElement> links = driver.findElements(By.cssSelector("#nav .home-links a"));
Assert.assertEquals(links.size(), 5);
for (WebElement l : links) {
System.out.println(l.getText() + " -> " + l.getAttribute("href"));
Assert.assertTrue(l.getAttribute("href").contains("#"));
}
}

@Test
public void sectionsVisibleTest() {
String[] ids = {"home", "about", "projects", "skills", "contact"};
for (String id : ids) {
Assert.assertTrue(driver.findElement(By.id(id)).isDisplayed(), "Section not visible: " + id);
}
}

@Test
public void navClickTest() {
driver.findElement(By.cssSelector("#nav a[href='#projects']")).click();
Assert.assertTrue(driver.getCurrentUrl().endsWith("#projects"));
Assert.assertTrue(driver.findElement(By.id("projects")).isDisplayed());
}

@Test
public void projectsCountTest() {
List<WebElement> cards = driver.findElements(By.cssSelector("#projects h3"));
System.out.println("Projects: " + cards.size());
Assert.assertTrue(cards.size() >= 10);
}

@Test
public void resumeLinkTest() {
WebElement resume = driver.findElement(By.cssSelector("a[href$='.pdf']"));
System.out.println("Resume: " + resume.getAttribute("href"));
Assert.assertTrue(resume.getAttribute("href").endsWith("Nikhil_Pratap_Singh_QA_Resume.pdf"));
}

@Test
public void socialLinksTest() {
String linkedin = driver.findElement(By.cssSelector("a[href*='linkedin.com/in/nikhil-pratap-singh']")).getAttribute("href");
String github = driver.findElement(By.cssSelector("a[href*='github.com/Nikhl098']")).getAttribute("href");
System.out.println("LinkedIn: " + linkedin);
System.out.println("GitHub: " + github);
Assert.assertTrue(linkedin.contains("linkedin.com/in/nikhil-pratap-singh"));
Assert.assertTrue(github.contains("github.com/Nikhl098"));
}

@Test
public void brokenImagesTest() {
JavascriptExecutor js = (JavascriptExecutor) driver;
Number broken = (Number) js.executeScript("return Array.from(document.images).filter(function(i){return i.complete && i.naturalWidth === 0;}).length;");
System.out.println("Broken images: " + broken);
Assert.assertEquals(broken.intValue(), 0);
}

@Test
public void contactFormTest() {
driver.findElement(By.id("cn")).sendKeys("Test User");
driver.findElement(By.id("ce")).sendKeys("test@example.com");
driver.findElement(By.id("cc")).sendKeys("Acme Pvt Ltd");
new Select(driver.findElement(By.id("cr"))).selectByVisibleText("Junior QA role");
driver.findElement(By.id("cm")).sendKeys("This is an automated test message.");

Assert.assertEquals(driver.findElement(By.id("cn")).getAttribute("value"), "Test User");
Assert.assertEquals(driver.findElement(By.id("ce")).getAttribute("value"), "test@example.com");

WebElement submit = driver.findElement(By.cssSelector("#cform button[type='submit']"));
JavascriptExecutor js = (JavascriptExecutor) driver;
js.executeScript("arguments[0].scrollIntoView({block:'center'});", submit);
js.executeScript("arguments[0].click();", submit);
Assert.assertTrue(driver.getTitle().contains("QA Tester"));
}

@AfterMethod
public void tearDown() {
driver.quit();
}
}
