import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)

@CucumberOptions(
        features = "src/test/resources/Kitapyurdu.feature", // Dosyanın tam yolunu verdik
        glue = "" // MySteps dosyan direkt java klasöründeyse böyle kalsın
)
public class Runner {
}
