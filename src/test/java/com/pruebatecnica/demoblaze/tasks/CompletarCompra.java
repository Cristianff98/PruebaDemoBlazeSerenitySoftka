package com.pruebatecnica.demoblaze.tasks;

import com.pruebatecnica.demoblaze.ui.CartPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.Map;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CompletarCompra implements Task {

    private final Map<String, String> datos;

    public CompletarCompra(Map<String, String> datos) {
        this.datos = datos;
    }

    public static CompletarCompra conDatos(Map<String, String> datos) {
        return Tasks.instrumented(CompletarCompra.class, datos);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CartPage.FILAS_PRODUCTOS_CARRITO, isVisible()).forNoMoreThan(20).seconds(),
                Click.on(CartPage.BTN_PLACE_ORDER),
                WaitUntil.the(CartPage.INPUT_NAME, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(datos.get("nombre")).into(CartPage.INPUT_NAME),
                Enter.theValue(datos.get("pais")).into(CartPage.INPUT_COUNTRY),
                Enter.theValue(datos.get("ciudad")).into(CartPage.INPUT_CITY),
                Enter.theValue(datos.get("tarjeta")).into(CartPage.INPUT_CARD),
                Enter.theValue(datos.get("mes")).into(CartPage.INPUT_MONTH),
                Enter.theValue(datos.get("anio")).into(CartPage.INPUT_YEAR),
                Click.on(CartPage.BTN_PURCHASE)
        );
    }
}