package com.Tests;

import org.testng.annotations.Test;

import com.Pages.LoginPage;
import com.Utilities.DPExcel;

public class LoginTest extends BaseTest {

    // Verify Login Page Title
    @Test(description = "Verify Login Page Title")
    public void verifyLoginPage() {

        LoginPage objLogin = new LoginPage(getDriver());
        objLogin.verifyPageTitle();
    }

    // Data Driven + Parallel Login Test
    @Test(
        dataProvider = "excelData",
        dataProviderClass = DPExcel.class,
        description = "Login Test with multiple credentials from Excel"
    )
    public void loginTest(String username, String password) {

        LoginPage objLogin = new LoginPage(getDriver());

        // Perform login
        objLogin.login(username, password);

        // Smart validation (handles both cases)
        if (username.equalsIgnoreCase("Admin")) {
            objLogin.verifyDashboard();
        } else {
            objLogin.verifyErrorMessage();
        }
    }
}