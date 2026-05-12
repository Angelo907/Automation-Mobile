package com.bdd.view;

import com.mobile.MobileBase;
import com.mobile.Util;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.logging.Level;

public class CatalogView extends MobileBase {

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"store item text\" and @text=\"Sauce Labs Backpack\"]")
    @iOSXCUITFindBy(accessibility = "Sauce Labs Backpack")
    private MobileElement productBackpak;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"store item text\" and @text=\"Sauce Labs Bolt T-Shirt\"]")
    @iOSXCUITFindBy(accessibility = "Sauce Labs Bolt T-Shirt")
    private MobileElement productTshirt;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"store item text\" and @text=\"Sauce Labs Bike Light\"]")
    @iOSXCUITFindBy(accessibility = "Sauce Labs Bike Light")
    private MobileElement productBike;


    public boolean validarPantalla(String sTitulo) {
        String sXPath = "//android.widget.TextView[@text='%s']";
        return isObjectVisibleBySeconds(getMobileElementByXPath(String.format(sXPath, sTitulo)), 2);
    }

    public void hacerClickProducto(String nombreProducto) {
        Util.logger(this.getClass()).log(Level.WARNING, "Buscando y haciendo clic en producto: " + nombreProducto);
        
        String xPathProducto = String.format("//android.widget.TextView[@content-desc=\"store item text\" and @text=\"%s\"]", nombreProducto);
        
        try {
            MobileElement producto = getMobileElementByXPath(xPathProducto);
            explicitWaiting(5000, driver -> ExpectedConditions.elementToBeClickable(producto));
            Util.takeScreenShoot();
            clickElement(producto);
            Util.logger(this.getClass()).log(Level.WARNING, "Producto seleccionado: " + nombreProducto);
            Util.takeScreenShoot();
        } catch (Exception e) {
            Util.logger(this.getClass()).log(Level.WARNING, "Error al hacer clic en el producto: " + e.getMessage());
            throw e;
        }
    }
}
