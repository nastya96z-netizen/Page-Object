package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pages.LoginPage;
import pages.RoomPage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class CreateRoomTest {
    @BeforeEach
    @Test
    public void addRoom(){

        LoginPage loginPage = new LoginPage();
        RoomPage roomPage = new RoomPage();
        loginPage.openPage().loginInput("admin", "password");
        loginPage.logoutButton.shouldHave(text("Logout"));
        roomPage.createRoom("104", "Twin", "true", "200", true);
        $(byText("104")).shouldBe(visible);

    }

}
