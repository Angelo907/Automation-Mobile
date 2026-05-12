package com.bdd.glue;

import com.bdd.step.HeaderStep;
import io.cucumber.java.es.Entonces;
import net.thucydides.core.annotations.Steps;
public class HeaderGlue {

    @Steps
    private HeaderStep headerStep;

    @Entonces("valido el carrito de compra actualice correctamente")
    public void validarCarritoActualice() {
        //int cantidadMinima = 1;
        int cantidadActual = headerStep.obtenerCantidadCarrito();

        headerStep.validarCarritoActualizado(cantidadActual);
    }
}

