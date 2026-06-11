package pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import static com.codeborne.selenide.Selenide.$;

public class CartPage {

    public SelenideElement mediumVaseOption = $(By.xpath("//*[contains(text(), 'Medium') or contains(@value, 'Medium')]"));
    public SelenideElement quantityInput = $(By.xpath("//input[@type='number' or contains(@class, 'quantity')]"));
    public SelenideElement addToCartButton = $(By.xpath("//button[contains(., 'Add') or contains(., 'Cart')]"));
    public SelenideElement cartIcon = $(By.xpath("//*[contains(@class, 'cart') or @href='/cart']"));
    public SelenideElement orderTotal = $(By.xpath("//*[contains(text(), 'Order total') or contains(text(), 'Total')]"));
}