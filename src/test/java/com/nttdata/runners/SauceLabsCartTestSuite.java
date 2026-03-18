package com.nttdata.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/SauceLabsCart.feature",
        glue = {"com.nttdata.stepsdefinitions"},
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class SauceLabsCartTestSuite {
}
