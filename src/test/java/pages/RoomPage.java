package pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.devtools.latest.input.Input;

import static com.codeborne.selenide.Selenide.*;

public class RoomPage {
    public SelenideElement roomNameInput = $("#roomName");
    public SelenideElement typeRoomSelect = $("#type");
    public SelenideElement accessibleSelect = $("#accessible");
    public SelenideElement roomPriceInput = $("#roomPrice");
    public SelenideElement wifiCheckbox = $("#wifiCheckbox");
    public SelenideElement tvCheckbox = $("#tvCheckbox");
    public SelenideElement radioCheckbox = $("#radioCheckbox");
    public SelenideElement refreshmentsCheckbox = $("#refreshCheckbox");
    public SelenideElement safeCheckbox = $("#safeCheckbox");
    public SelenideElement viewsCheckbox = $("#viewsCheckbox");
    public SelenideElement createButton = $("#createRoom");

    public void createRoom(String number, String type, String accessible, String price, boolean needWifi) {
        roomNameInput.setValue(number);
        typeRoomSelect.selectOption(type);
        accessibleSelect.selectOption(accessible);
        roomPriceInput.setValue(price);
        wifiCheckbox.setSelected(needWifi);
        createButton.click();
    }
}

