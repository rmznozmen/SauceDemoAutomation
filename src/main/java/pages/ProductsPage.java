package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.List;
import java.util.stream.Collectors;

public class ProductsPage extends BasePage {

    private By addToCartButtons = By.cssSelector(".inventory_item button");
    private By priceElements = By.cssSelector(".inventory_item_price");
    private By cartBadge = By.className("shopping_cart_badge");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public double getHighestPrice() {
        List<Double> prices = driver.findElements(priceElements)
                .stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "")))
                .collect(Collectors.toList());
        return prices.stream().max(Double::compare).orElse(0.0);
    }

    public void addHighestPriceItemToCart() {
        List<Double> prices = driver.findElements(priceElements)
                .stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "")))
                .collect(Collectors.toList());
        int index = prices.indexOf(getHighestPrice());
        driver.findElements(addToCartButtons).get(index).click();
        logger.info("Added highest price item: ${}", getHighestPrice());
    }

    public int getCartItemCount() {
        try {
            return Integer.parseInt(getText(cartBadge));
        } catch (Exception e) {
            return 0;
        }
    }
}
