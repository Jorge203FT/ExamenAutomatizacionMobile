package com.nttdata.steps;

import com.nttdata.screens.SauceLabsCartScreen;
import net.thucydides.core.annotations.Step;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver;

public class SauceLabsCartSteps {

    private WebDriverWait wait = new WebDriverWait(getDriver(), 15);

    @Step
    public void validarAplicacion() {
        WebElement titulo = wait.until(
                ExpectedConditions.visibilityOfElementLocated(SauceLabsCartScreen.tituloProducts)
        );
        Assert.assertTrue(titulo.isDisplayed());
    }

    @Step
    public void validarGaleria() {
        WebElement producto = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//android.widget.TextView[@text='Sauce Labs Backpack']")
                )
        );
        Assert.assertTrue(producto.isDisplayed());
    }

    @Step
    public void seleccionarProducto(String nombre) {
        WebElement producto = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//android.widget.ImageView[@content-desc='" + nombre + "']")
                )
        );
        producto.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(SauceLabsCartScreen.addToCart));
    }




    @Step
    public void agregarCantidad(int unidades) {
        if (unidades > 1) {
            for (int i = 1; i < unidades; i++) {
                WebElement botonMas = wait.until(
                        ExpectedConditions.elementToBeClickable(SauceLabsCartScreen.aumentarCantidad)
                );
                botonMas.click();
            }
        }
    }

    @Step
    public void agregarAlCarrito() {
        WebElement botonAdd = wait.until(
                ExpectedConditions.elementToBeClickable(
                        SauceLabsCartScreen.addToCart
                )
        );
        botonAdd.click();
    }



    @Step
    public void validarCarrito(String nombreProducto) {
        abrirCarrito();
        validarProductoEnCarrito(nombreProducto);
    }

@Step
public void abrirCarrito() {
    WebElement carrito = wait.until(
            ExpectedConditions.elementToBeClickable(SauceLabsCartScreen.carritoIcon)
    );
    carrito.click();

    try { Thread.sleep(2000); } catch (Exception e) {}
}

@Step
public void validarProductoEnCarrito(String nombreProducto) {
    WebElement producto = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//android.widget.TextView[@text='" + nombreProducto + "']")
            )
    );
    Assert.assertTrue(producto.isDisplayed());
}


}