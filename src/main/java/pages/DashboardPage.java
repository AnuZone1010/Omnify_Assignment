package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {

	    private WebDriver driver;

	    private By pimMenu = By.xpath("//span[text()='PIM']");
	    private By logoutMenu = By.xpath("//span[@class='oxd-userdropdown-tab']");
	    private By logoutBtn = By.xpath("//a[text()='Logout']");

	    public DashboardPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void navigateToPIM() {
	        driver.findElement(pimMenu).click();
	    }

	    public void logout() {
	        driver.findElement(logoutMenu).click();
	        driver.findElement(logoutBtn).click();
	    }
	}

		

	


