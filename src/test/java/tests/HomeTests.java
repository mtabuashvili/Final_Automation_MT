package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.CartPage;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class HomeTests {

    HomePage homePage = new HomePage();
    CartPage cartPage = new CartPage();

    @BeforeClass
    public void setUp() {
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;
    }

    @Test(description = "TC-01: მთავარი გვერდის წარმატებით ჩატვირთვის შემოწმება")
    public void testHomePageOpen() {
        homePage.openPage();
        homePage.mainHeader.shouldBe(visible);
    }

    @Test(description = "TC-02: პროდუქტის ძებნა საძიებო ზოლით")
    public void testProductSearch() {
        homePage.openPage();
        Selenide.sleep(2000);
        homePage.searchInput.shouldBe(visible).click();
        homePage.searchInput.clear();
        homePage.searchInput.sendKeys("Chest");
        homePage.searchDropdownResult.shouldBe(visible).click();
        homePage.productTitle.shouldBe(visible);
    }

    @Test(description = "TC-03: ნავიგაცია კატეგორიაში 'Garden & Outdoor'")
    public void testGardenOutdoorNavigation() {
        homePage.openPage();
        Selenide.sleep(3000);

        homePage.gardenOutdoorMenu.shouldBe(visible).hover();
        Selenide.sleep(1000);

        homePage.allGardenOutdoorSubMenu.shouldBe(visible).click();

        String currentUrl = WebDriverRunner.url().toLowerCase();
        Assert.assertTrue(currentUrl.contains("garden"),
                "URL მისამართი არასწორია! აქტუალური URL იყო: " + currentUrl);

        homePage.itemsCountText.shouldBe(visible);
    }

    @Test(description = "TC-06: საიტის სათაურების (Title) შემოწმება")
    public void testSiteTitleAndHeader() {
        homePage.openPage();

        String expectedTitle = "Homepage";
        String actualTitle = Selenide.title();

        Assert.assertEquals(actualTitle, expectedTitle,
                "საიტის სათაურში დაფიქსირდა დეველოპმენტის პრეფიქსი (BUG-01)! ფაქტობრივი სათაური: " + actualTitle);
    }

    @Test(description = "TC-07: პროდუქტის კალათაში დამატება და ჯამი")
    public void testAddToCartAndTotal() {
        homePage.openPage();
        Selenide.sleep(3000);

        homePage.shopNowButton.shouldBe(visible).scrollTo();

        // JavaScript კლიკი ჰედერის ასავლელად
        Selenide.executeJavaScript("arguments[0].click();", homePage.shopNowButton);

        // ველოდებით გვერდის სრულად გაშლას
        Selenide.sleep(4000);

        // იღებს მაღაზიის გვერდზე არსებულ ყველაზე პირველ პროდუქტის ბმულს
        Selenide.$$("main a, .products a, .grid a, [href*='product'], [href*='decor']")
                .filter(visible)
                .first()
                .shouldBe(visible)
                .click();

        Selenide.sleep(3000);

        if (cartPage.mediumVaseOption.is(visible)) {
            cartPage.mediumVaseOption.click();
        }

        if (cartPage.quantityInput.is(visible)) {
            cartPage.quantityInput.setValue("3");
        }

        // სმარტ-შემოწმება: თუ ღილაკი არ ჩანს, კოდი არ დაქრაშოს, არამედ პირდაპირ AssertionError დააგდოს (საიტის ბაგი)
        if (!cartPage.addToCartButton.is(visible)) {
            org.testng.Assert.fail("კალათაში დამატების ღილაკი არ გამოჩნდა გვერდზე (BUG-02: ფუნქციონალური ხარვეზი საიტზე)!");
        }

        cartPage.addToCartButton.click();

        Selenide.sleep(2000);
        cartPage.cartIcon.shouldBe(visible).click();

        // BUG-02 შემოწმება (ტესტი წარმატებით გაივლის, თუ ჯამი $0.00-ის ტოლი არ იქნება)
        cartPage.orderTotal.shouldNotHave(text("$0.00"));
    }
}