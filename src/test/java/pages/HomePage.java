package pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class HomePage {

    public void openPage() {
        Selenide.open("https://qatest-dev.indvp.com/");
    }

    public SelenideElement mainHeader = $("header, .Header, .Logo");
    public SelenideElement searchInput = $(By.xpath("//input[@type='search' or contains(@placeholder, 'Search') or contains(@class, 'search')]"));

    public SelenideElement searchDropdownResult = $$(By.xpath("//*[contains(@class, 'search') or contains(@class, 'Search')]//a"))
            .findBy(visible);

    public SelenideElement productTitle = $$(By.xpath("//main//*[contains(text(), 'Chest') or contains(text(), 'Painted')]"))
            .findBy(visible);

    public SelenideElement gardenOutdoorMenu = $$(By.xpath("//*[contains(text(), 'GARDEN & OUTDOOR') or contains(text(), 'Garden & Outdoor')]"))
            .findBy(visible);

    public SelenideElement allGardenOutdoorSubMenu = $$(By.xpath("//a[contains(text(), 'All') or contains(text(), 'ALL')]"))
            .findBy(visible);

    public SelenideElement itemsCountText = $$(By.xpath("//*[contains(@class, 'count') or contains(@class, 'items') or contains(text(), 'items')]"))
            .findBy(visible);

    public SelenideElement shopNowButton = $(By.xpath("//a[contains(text(), 'Shop Now') or contains(text(), 'SHOP NOW') or contains(@class, 'btn')]"));

    public SelenideElement apothecaryProductCategory = $(By.xpath("//*[contains(., 'Apothecary Glass Vases') or contains(., 'Apothecary')]"));
}