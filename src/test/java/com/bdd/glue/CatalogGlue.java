package com.bdd.glue;


import com.bdd.step.CatalogStep;
import io.cucumber.java.es.Y;
import net.thucydides.core.annotations.Steps;
import org.junit.Assert;

public class CatalogGlue {

    @Steps
    private CatalogStep catalogStep;

    @Y("valido que carguen correctamente los productos {string}")
    public void meMuestraLaPantallaDe(String sTitulo) {
        Assert.assertTrue("No mostro pantalla: "+sTitulo, catalogStep.validarPantalla(sTitulo));
    }

}
