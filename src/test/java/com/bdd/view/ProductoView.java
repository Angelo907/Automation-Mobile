package com.bdd.view;

import com.mobile.MobileBase;
import com.mobile.Util;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.logging.Level;

public class ProductoView extends MobileBase {

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc=\"counter plus button\"]/android.widget.ImageView")
    @iOSXCUITFindBy(accessibility = "counter plus button")
    private MobileElement btnPlus;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc=\"counter minus button\"]/android.widget.ImageView")
    @iOSXCUITFindBy(accessibility = "counter minus button")
    private MobileElement btnMinus;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"counter amount\"]")
    @iOSXCUITFindBy(accessibility = "counter amount")
    private MobileElement cantidadProductos;

    @AndroidFindBy(accessibility = "Add To Cart button")
    @iOSXCUITFindBy(accessibility = "Add To Cart button")
    private MobileElement btnAgregarCarrito;


    public void aumentarCantidadProducto(int cantidad) {
        Util.logger(this.getClass()).log(Level.WARNING, "Aumentando cantidad de producto a: " + cantidad);
        
        for (int i = 1; i < cantidad; i++) {
            explicitWaiting(2000, driver -> ExpectedConditions.elementToBeClickable(btnPlus));
            clickElement(btnPlus);
            Util.explicitWait(1);
        }
    }

    public String obtenerCantidadActual() {
        explicitWaiting(2000, driver -> ExpectedConditions.visibilityOf(cantidadProductos));
        String cantidad = getText(cantidadProductos);
        Util.logger(this.getClass()).log(Level.WARNING, "Cantidad actual del producto: " + cantidad);
        return cantidad;
    }

    public void clickAgregarCarrito() {
        explicitWaiting(3000, driver -> ExpectedConditions.elementToBeClickable(btnAgregarCarrito));
        Util.logger(this.getClass()).log(Level.WARNING, "Agregando producto al carrito");
        Util.takeScreenShoot();
        clickElement(btnAgregarCarrito);
        Util.takeScreenShoot();
    }
}
