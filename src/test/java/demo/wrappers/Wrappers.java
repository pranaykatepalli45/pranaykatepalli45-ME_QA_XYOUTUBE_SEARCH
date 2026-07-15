package demo.wrappers;

import org.apache.commons.math3.analysis.function.Exp;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    WebDriver driver;
    WebDriverWait wait;
    SoftAssert softAssert = new SoftAssert();

    public Wrappers(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openUrl(String Url) {
        try {
            driver.get(Url);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void click(WebElement element) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void printAboutpage(WebElement element, WebElement message) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            wait.until(ExpectedConditions.visibilityOf(message));
            System.out.println(element.getText());
            System.out.println(message.getText());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void scrollRight(WebElement element) {
        try {
            while (true) {
                try {
                    wait.until(ExpectedConditions.elementToBeClickable(element));
                    element.click();
                } catch (Exception e) {
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void checkfilmCategory(WebElement element, String Category) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            softAssert.assertTrue(element.getText().contains(Category), "Expected category is not displaying");
            // softAssert.assertAll();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void checkMatureRating(WebElement element, String rating) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            softAssert.assertTrue(element.getText().equals(rating), "Expected mature rating is not displaying");
            // softAssert.assertAll();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String printPlaylistName(WebElement element) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            return element.getText();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void tracksCount(WebElement element, int ExpectedCount) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));

            String tracks = element.getText();

            int n = Integer.parseInt(tracks.replaceAll("[^0-9]", ""));

            softAssert.assertEquals(n, ExpectedCount, "Number of tracks listed is above: " + ExpectedCount);

            System.out.println("Number of tracks listed: " + n);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void printLatestnewsPosts(List<WebElement> titles, List<WebElement> body, List<WebElement> likes) {
        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(titles));
            wait.until(ExpectedConditions.visibilityOfAllElements(body));
            wait.until(ExpectedConditions.visibilityOfAllElements(likes));

            for (WebElement element : titles) {
                System.out.println(element.getText());
            }

            for (WebElement element : body) {
                System.out.println(element.getText());
            }

            int sum = 0;
            for (WebElement element : likes) {
                String s = element.getText();
                int n = Integer.parseInt(s.replaceAll("[^0-9]", ""));

                sum += n;
                // Thread.sleep(5000);
            }

            System.out.println("Total number of likes: " + sum);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchItem(WebElement element, String item) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            element.sendKeys(item + Keys.ENTER);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void countViews(List<WebElement> elements, String count) {
        try {
            long sum = 0;
            int size = 0;

            long target = Long.parseLong(count.replace("CR", "").trim()) * 1000000;

            // System.out.println(target);

            // String s = elements.get(0).getText().toLowerCase();

            while (sum < target) {

                if (sum > 0) {
                    JavascriptExecutor js = (JavascriptExecutor) driver;
                    js.executeScript("window.scrollBy(0,800)");
                    Thread.sleep(3000);
                }

                wait.until(ExpectedConditions.visibilityOfAllElements(elements));

                for (int i = size; i < elements.size(); i++) {
                    String s = elements.get(i).getText().toLowerCase();
                    s = s.replace(" views", "");
                    // System.out.println(s);
                    double views = 0;
                    if (s.endsWith("k")) {
                        views = Double.parseDouble(s.replace("k", "")) * 1000;
                    } else if (s.endsWith("m")) {
                        views = Double.parseDouble(s.replace("m", "")) * 1000000;
                    } else if (s.endsWith("b")) {
                        views = Double.parseDouble(s.replace("b", "")) * 1000000000;
                    } else {
                        views = Double.parseDouble(s);
                    }

                    // System.out.println(views);

                    sum += (long) views;

                    // System.out.println(sum);

                    if (sum >= target) {
                        size = elements.size();
                        break;
                    }
                }
            }
            System.out.println(sum);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
