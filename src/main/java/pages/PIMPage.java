package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PIMPage {

    private WebDriver driver;

    private By addEmployeeBtn = By.xpath("//a[text()='Add Employee']");
    private By firstNameField = By.name("firstName");
    private By lastNameField = By.name("lastName");
    private By saveBtn = By.xpath("//button[@type='submit']");
    private By employeeListBtn = By.xpath("//a[text()='Employee List']");
    private By employeeNameSearch = By.xpath("//input[@placeholder='Type for hints...']");
    private By searchBtn = By.xpath("//button[@type='submit']");

    public PIMPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addEmployee(String firstName, String lastName) {
        driver.findElement(addEmployeeBtn).click();
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(saveBtn).click();
    }

    public boolean searchEmployee(String name) {
        driver.findElement(employeeListBtn).click();
        driver.findElement(employeeNameSearch).sendKeys(name);
        driver.findElement(searchBtn).click();
        return driver.getPageSource().contains(name);
    }
}




