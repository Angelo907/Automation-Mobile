package com.bdd.step;

import com.bdd.view.CatalogView;
import com.bdd.view.ProductoView;
import com.mobile.Util;
import net.thucydides.core.annotations.Step;

public class ProductoStep {

    @Step
    public void seleccionarProducto(String nombreProducto) {
        new CatalogView().hacerClickProducto(nombreProducto);
        Util.takeScreenShoot();
    }

    @Step
    public void aumentarCantidadProducto(int cantidad) {
        ProductoView productoView = new ProductoView();
        productoView.aumentarCantidadProducto(cantidad);
        Util.takeScreenShoot();
    }

    @Step
    public void agregarProducto() {
        new ProductoView().clickAgregarCarrito();
        Util.takeScreenShoot();
    }

    @Step
    public void agregarProductoCarrito(String nombreProducto, int cantidad) {
        seleccionarProducto(nombreProducto);
        aumentarCantidadProducto(cantidad);
        agregarProducto();
    }
}

