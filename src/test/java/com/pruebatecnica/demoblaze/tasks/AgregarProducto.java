package com.pruebatecnica.demoblaze.tasks;

import com.pruebatecnica.demoblaze.ui.HomePage;
import com.pruebatecnica.demoblaze.ui.ProductPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AgregarProducto implements Task {

    private final String nombreProducto;

    public AgregarProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public static AgregarProducto llamado(String nombreProducto) {
        return Tasks.instrumented(AgregarProducto.class, nombreProducto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(HomePage.productoPorNombre(nombreProducto), isVisible()).forNoMoreThan(20).seconds(),
                Click.on(HomePage.productoPorNombre(nombreProducto)),
                WaitUntil.the(ProductPage.BTN_ADD_TO_CART, isVisible()).forNoMoreThan(20).seconds(),
                Click.on(ProductPage.BTN_ADD_TO_CART)
        );

        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        Alert alert = new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.alertIsPresent());
        String mensaje = alert.getText();
        alert.accept();

        if (!"Product added".equals(mensaje) && !"Product added.".equals(mensaje)) {
            throw new AssertionError("Demoblaze no confirmó que se agregó " + nombreProducto + ": " + mensaje);
        }

        actor.attemptsTo(
                Click.on(HomePage.LINK_HOME)
        );
    }
}