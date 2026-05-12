package com.bdd.view;

import com.mobile.MobileBase;
import com.mobile.Util;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.logging.Level;

public class HeaderView extends MobileBase {

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='cart badge']//android.widget.TextView")
    @iOSXCUITFindBy(accessibility = "cart badge")
    private MobileElement cantidadCarrito;

    public int obtenerCantidadCarrito() {
        try {
            explicitWaiting(3000, driver -> ExpectedConditions.visibilityOf(cantidadCarrito));
            String cantidad = getText(cantidadCarrito);
            Util.logger(this.getClass()).log(Level.WARNING, "Cantidad actual en carrito: " + cantidad);
            return Integer.parseInt(cantidad);
        } catch (Exception e) {
            Util.logger(this.getClass()).log(Level.WARNING, "Error al obtener cantidad del carrito: " + e.getMessage());
            return 0;
        }
    }

    public boolean validarCantidadCarrito(int cantidadEsperada) {
        int cantidadActual = obtenerCantidadCarrito();
        boolean esValida = cantidadActual == cantidadEsperada;
        
        if (esValida) {
            Util.logger(this.getClass()).log(Level.WARNING, 
                "✓ Carrito validado correctamente: " + cantidadActual + " productos");
        } else {
            Util.logger(this.getClass()).log(Level.WARNING, 
                "✗ Error en carrito. Esperado: " + cantidadEsperada + ", Actual: " + cantidadActual);
        }
        
        Util.takeScreenShoot();
        return esValida;
    }
}
