package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pages.LoginPage;

import static com.codeborne.selenide.Condition.text;


public class LoginTest {
    @BeforeEach

    @Test
    public void addRoom(){
        LoginPage loginPage = new LoginPage();
        loginPage.openPage().loginInput("admin", "password");
        loginPage.logoutButton.shouldHave(text("Logout"));

    }
}

