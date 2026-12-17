package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class LoginPage {
        public SelenideElement usernameInput = $("#username");
        public SelenideElement passwordInput = $("#password");
        public SelenideElement loginButton = $("#doLogin");
        public SelenideElement logoutButton = $x("//*[@id=\"navbarSupportedContent\"]/ul[2]/li[2]/button");

        public LoginPage openPage() {
            open("https://automationintesting.online/admin");
            return this;
        }

        public void loginInput(String username, String password) {
            usernameInput.setValue(username);
            passwordInput.setValue(password);
            loginButton.click();
        }
    }