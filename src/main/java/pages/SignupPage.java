package pages;

import org.openqa.selenium.WebDriver;

public class SignupPage {
    private WebDriver driver;

    public SignupPage(WebDriver driver) {
        this.driver = driver;
    }

    public void signup(){
        System.out.println("we are inside signup");
    }
}
