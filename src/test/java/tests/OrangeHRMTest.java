package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;
import pages.PIMPage;

public class OrangeHRMTest extends BaseTest {

    @Test
    public void testEmployeeWorkflow() {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        PIMPage pimPage = new PIMPage(driver);

        loginPage.login("Admin", "admin123");
        dashboardPage.navigateToPIM();

        String[][] employees = {
            {"John", "Doe"},
            {"Emma", "Smith"},
            {"Robert", "Brown"},
            {"Sophia", "Johnson"}
        };

        for (String[] emp : employees) {
            pimPage.addEmployee(emp[0], emp[1]);
        }

        for (String[] emp : employees) {
            boolean found = pimPage.searchEmployee(emp[0]);
            Assert.assertTrue(found, "Employee not found: " + emp[0]);
            System.out.println(emp[0] + " Name Verified");
        }

        dashboardPage.logout();
    }



	}


