import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTestCase {
    public static void main(String[] args) {
        System.out.println("Hello");
        // launching the browser (Chrome)
        //ChromeDriver driver = new ChromeDriver();
        //OR
        WebDriver driver = new ChromeDriver();


        // Open url https://demo.opencart.com
        driver.get("https://facebook.com");


        // validate title
        String act_title = driver.getTitle();
        System.out.println(act_title);

        String exp_title = "Facebook";

        if (act_title.equals(exp_title)){
            System.out.println("Test PASSED");
        }
        else {
            System.out.println("Test FAILED");
        }

        driver.close();




    }
}
