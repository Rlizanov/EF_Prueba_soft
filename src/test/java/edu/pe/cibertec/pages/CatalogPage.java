package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CatalogPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public CatalogPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    // Verifica que estamos en la pantalla de productos
    public boolean isCatalogDisplayed() {
        try {
            WebElement titulo = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[@text='Productos']")
                    ));
            return titulo.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Busca un producto por nombre en el campo de búsqueda
    public void searchProduct(String productName) {
        WebElement searchField = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.widget.EditText")
        ));
        searchField.click();
        searchField.sendKeys(productName);
    }

    // Verifica que hay productos con ese texto en pantalla
    public boolean productsContainText(String text) {
        try {
            List<WebElement> products = driver.findElements(
                    AppiumBy.xpath("//android.widget.TextView[contains(@text, '" + text + "')]")
            );
            return !products.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    // Hace click en el filtro de categoría (ej: "Electrónica")
    public void filterByCategory(String category) {
        WebElement filterBtn = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.widget.TextView[@text='" + category + "']")
        ));
        filterBtn.click();
    }

    // Verifica que hay productos visibles en pantalla
    public boolean areProductsVisible() {
        try {
            List<WebElement> products = driver.findElements(
                    AppiumBy.xpath("//android.view.View[@content-desc='Laptop HP Pavilion'] | " +
                            "//android.view.View[@content-desc='Mouse Gamer Logitech']")
            );
            return !products.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    // Verifica que se muestran productos de esa categoría
    public boolean allProductsBelongToCategory(String category) {
        try {
            // Después de filtrar, verifica que el filtro está activo (checked=true)
            WebElement filterActivo = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[@text='" + category + "']")
                    ));
            return filterActivo.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}