package com.bdd.runner;

import com.mobile.Util;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;

/**
 * @author Karla Ccallo
 *
 * EJECUCIÓN:
 * Para ejecutar todos los tests:
 *   mvn clean verify
 *
 * Para ejecutar solo login:
 *   mvn clean verify -Dcucumber.filter.tags="@login"
 *
 * Para ejecutar solo carrito:
 *   mvn clean verify -Dcucumber.filter.tags="@carrito"
 */
@RunWith(Cucumber.class)
@CucumberOptions(plugin = {"json:target/build/cucumber.json"},
        publish = true,
        glue = "com.bdd.glue",
        features = "src/test/resources/features",
        stepNotifications = true
)
public class RunnerTest {
    @BeforeClass
    public static void beforeExecution() {
        Util.logger(RunnerTest.class).info("BEFORE >>>");
    }

    @AfterClass
    public static void afterExecution() {
        Util.logger(RunnerTest.class).info("AFTER >>>");
    }
}
