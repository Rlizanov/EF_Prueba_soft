package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.CatalogPage;
import edu.pe.cibertec.pages.LoginPage;
import edu.pe.cibertec.pages.HomePage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class CatalogSteps {

    private AndroidDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;
    private CatalogPage catalogPage;

    @Before("@catalogo")
    public void setUp() {
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        catalogPage = new CatalogPage(driver);
    }

    @After("@catalogo")
    public void tearDown() {
        AppiumConfig.quitDriver();
    }

    /*@Given("que el usuario esta logueado en la aplicacion")
    public void queElUsuarioEstaLogueado() {
        loginPage.enterEmail("admin@test.com");
        loginPage.enterPassword("123456");
        loginPage.clickLoginButton();

        Assertions.assertTrue(
                homePage.isHomePageDisplayed(),
                "ERROR: No se pudo hacer login"
        );
    }*/

    @Given("que el usuario esta en el catalogo")
    public void queElUsuarioEstaEnElCatalogo() {
        loginPage.enterEmail("admin@test.com");
        loginPage.enterPassword("123456");
        loginPage.clickLoginButton();

        Assertions.assertTrue(
                catalogPage.isCatalogDisplayed(),
                "ERROR: El catálogo no está visible"
        );
    }

    @When("navega al catalogo de productos")
    public void navegaAlCatalogo() {
        Assertions.assertTrue(
                catalogPage.isCatalogDisplayed(),
                "ERROR: No se puede navegar al catálogo"
        );
    }

    @When("busca el producto {string}")
    public void buscaElProducto(String producto) {
        catalogPage.searchProduct(producto);
    }

    @When("filtra los productos por la categoria {string}")
    public void filtraLosProductosPorCategoria(String categoria) {
        catalogPage.filterByCategory(categoria);
    }

    @Then("deberia ver la lista de productos disponibles")
    public void deberiaVerLaListaDeProductos() {
        Assertions.assertTrue(
                catalogPage.areProductsVisible(),
                "ERROR: La lista de productos no está visible"
        );
    }

    @Then("deberia ver productos que contengan {string}")
    public void deberiaVerProductosQueContengan(String texto) {
        Assertions.assertTrue(
                catalogPage.productsContainText(texto),
                "ERROR: No se encontraron productos con: " + texto
        );
    }

    @Then("deberia ver solo productos de la categoria {string}")
    public void deberiaVerSoloProductosDeLaCategoria(String categoria) {
        Assertions.assertTrue(
                catalogPage.allProductsBelongToCategory(categoria),
                "ERROR: No se filtraron productos por categoría: " + categoria
        );
    }
}