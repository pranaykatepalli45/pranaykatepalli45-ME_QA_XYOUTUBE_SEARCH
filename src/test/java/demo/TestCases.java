package demo;

import org.checkerframework.checker.units.qual.s;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;
import java.util.logging.Level;

import demo.utils.ExcelDataProvider;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases extends ExcelDataProvider{ // Lets us read the data
        ChromeDriver driver;

        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
         */

        /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
         */

        @Test
        public void testCase01(){
                Wrappers w = new Wrappers(driver);

                w.openUrl("https://www.youtube.com/");

                Assert.assertTrue(driver.getCurrentUrl().contains("youtube"));

                WebElement about = driver.findElement(By.xpath("//a[text() = 'About']"));

                w.click(about);

                Assert.assertTrue(driver.getCurrentUrl().contains("about"));

                WebElement aboutTitle = driver.findElement(By.xpath("//h1"));

                WebElement message = driver.findElement(By.xpath("//h1/following-sibling::p"));

                w.printAboutpage(aboutTitle, message);

                System.out.println("TestCase01 passed");
        }

        @Test
        public void testCase02(){
                Wrappers w = new Wrappers(driver);

                w.openUrl("https://www.youtube.com/");

                Assert.assertTrue(driver.getCurrentUrl().contains("youtube"));

                WebElement Films = driver.findElement(By.xpath("//yt-formatted-string[text() = 'Films']"));

                w.click(Films);

                //verify top selling section is displaying
                WebElement sectionName = driver.findElement(By.xpath("//span[@id='title']"));

                Assert.assertTrue(sectionName.getText().equalsIgnoreCase("Top selling"));
                
                //Scroll to Extreme right
                WebElement rightScroll = driver.findElement(By.xpath("//div[@id='right-arrow']/descendant::button"));

                w.scrollRight(rightScroll);

                WebElement filmCategory = driver.findElement(By.xpath("(//span[contains(@class, 'grid-movie-renderer-metadata')])[last()]"));

                w.checkfilmCategory(filmCategory, "Drama");

                WebElement matureRating = driver.findElement(By.xpath("(//ytd-grid-movie-renderer/descendant::div[@class = 'ytBadgeShapeText'])[last()]"));

                w.checkMatureRating(matureRating, "A");

                System.out.println("TestCase02: Done");
        }

        @Test
        public void testCase03(){
                Wrappers w = new Wrappers(driver);

                w.openUrl("https://www.youtube.com/");

                Assert.assertTrue(driver.getCurrentUrl().contains("youtube"));

                WebElement Music = driver.findElement(By.xpath("//yt-formatted-string[text() = 'Music']"));

                w.click(Music);

                //identify most right playlist on 1st section
                WebElement getFirstSecLastPlaylist = driver.findElement(By.xpath("(//span[@id='title'])[1]//ancestor::ytd-rich-shelf-renderer/descendant::h3[last()]"));

                String PlayListName = w.printPlaylistName(getFirstSecLastPlaylist);

                System.out.println("Name of the playlist on the most right: "+PlayListName);
                
                //identify trackslisted from most right playlist on 1st section
                WebElement chkTracksListed = driver.findElement(By.xpath("(//span[@id='title'])[1]//ancestor::ytd-rich-shelf-renderer/descendant::div[@class = 'ytBadgeShapeText'][last()]"));

                w.tracksCount(chkTracksListed, 50);

                System.out.println("TestCase03: Done");
        }

        @Test
        public void testCase04(){
                Wrappers w = new Wrappers(driver);

                w.openUrl("https://www.youtube.com/");

                Assert.assertTrue(driver.getCurrentUrl().contains("youtube"));

                WebElement learnMore = driver.findElement(By.xpath("//yt-formatted-string[text() = 'Show more']"));

                w.click(learnMore);

                WebElement News = driver.findElement(By.xpath("//yt-formatted-string[text() = 'News']"));

                w.click(News);

                List<WebElement> titles = driver.findElements(By.xpath("//a[@id= 'author-text']/span"));

                List<WebElement> body = driver.findElements(By.xpath("//yt-formatted-string[@id= 'home-content-text' and @slot = 'content']"));

                List<WebElement> likes = driver.findElements(By.xpath("//span[@id = 'vote-count-middle']"));

                w.printLatestnewsPosts(titles, body, likes);

                System.out.println("TestCase04: Done");
        }

        @Test (dataProvider = "item_to_be_searched")
        public void testCase05(String item, String target) throws InterruptedException{
                Wrappers w = new Wrappers(driver);

                w.openUrl("https://www.youtube.com/");

                Assert.assertTrue(driver.getCurrentUrl().contains("youtube"));

                WebElement searchBox = driver.findElement(By.xpath("//input[@placeholder ='Search']"));

                w.searchItem(searchBox, item);

                Thread.sleep(5000);

                List<WebElement> views = driver.findElements(By.xpath("//span[contains(@class, 'inline-metadata-item')][1]"));

                w.countViews(views, target);

                System.out.println("TestCase05: Done");
        }

        @DataProvider (name = "item_to_be_searched")
        public Object[][] item_search() {
                return new Object[][] {
                        {"Movies","10CR"},
                        {"Music","10CR"},
                        {"Games","10CR"},
                        {"India","10CR"},
                        {"UK","10CR"}
                };
        }

        @BeforeTest
        public void startBrowser() {
                System.setProperty("java.util.logging.config.file", "logging.properties");

                // NOT NEEDED FOR SELENIUM MANAGER
                // WebDriverManager.chromedriver().timeout(30).setup();

                ChromeOptions options = new ChromeOptions();
                LoggingPreferences logs = new LoggingPreferences();

                logs.enable(LogType.BROWSER, Level.ALL);
                logs.enable(LogType.DRIVER, Level.ALL);
                options.setCapability("goog:loggingPrefs", logs);
                options.addArguments("--remote-allow-origins=*");

                System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

                driver = new ChromeDriver(options);

                driver.manage().window().maximize();

                System.out.println("Browser Lanuched");
        }

        @AfterTest
        public void endTest() {
                driver.close();
                driver.quit();

        }
}