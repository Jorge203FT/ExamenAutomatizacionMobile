package com.nttdata.screens;

import org.openqa.selenium.By;

public class SauceLabsCartScreen {

    public static By tituloProducts = By.xpath("//android.widget.TextView[@text='Products']");
    public static By addToCart = By.id("com.saucelabs.mydemoapp.android:id/cartBt");
    public static By carritoIcon = By.id("com.saucelabs.mydemoapp.android:id/cartIV");
    public static By aumentarCantidad = By.id("com.saucelabs.mydemoapp.android:id/plusIV");
}
