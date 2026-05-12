package com.bdd.step;

import com.bdd.view.HeaderView;
import com.mobile.Util;
import net.thucydides.core.annotations.Step;
import org.junit.Assert;

public class HeaderStep {

    @Step
    public void validarCarritoActualizado(int cantidadEsperada) {
        HeaderView headerView = new HeaderView();
        boolean esValido = headerView.validarCantidadCarrito(cantidadEsperada);

        Assert.assertTrue(
            "El carrito no se actualizó correctamente. Esperado: " + cantidadEsperada,
            esValido
        );

        Util.takeScreenShoot();
    }

    @Step
    public int obtenerCantidadCarrito() {
        int cantidad = new HeaderView().obtenerCantidadCarrito();
        Util.logger(this.getClass()).log(java.util.logging.Level.WARNING, "Cantidad en carrito: " + cantidad);
        return cantidad;
    }
}

