package com.nttdata.stepsdefinitions;

import com.nttdata.steps.SauceLabsCartSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class SauceLabsCartStepDef {

    SauceLabsCartSteps steps = new SauceLabsCartSteps();

    @Given("estoy en la aplicación de SauceLabs")
    public void estoyEnLaApp() {
        steps.validarAplicacion();
    }

    @And("valido que carguen correctamente los productos en la galeria")
    public void validoGaleria() {
        steps.validarGaleria();
    }

    private String productoSeleccionado;
    @When("agrego {int} del siguiente producto {string}")
    public void agregoProducto(int unidades, String producto) {
        productoSeleccionado = producto;
        steps.seleccionarProducto(producto);
        steps.agregarCantidad(unidades);
        steps.agregarAlCarrito();
    }

    @Then("valido el carrito de compra actualice correctamente")
    public void validoCarrito() {
        steps.validarCarrito(productoSeleccionado);
    }




}
