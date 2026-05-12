package com.bdd.glue;

import com.bdd.step.ProductoStep;
import io.cucumber.java.es.Cuando;
import net.thucydides.core.annotations.Steps;

public class ProductoGlue {

    @Steps
    private ProductoStep productoStep;

    @Cuando("agrego {int} del siguiente producto {string}")
    public void agregarProductos(int unidades, String producto) {
        productoStep.agregarProductoCarrito(producto, unidades);
    }
}

