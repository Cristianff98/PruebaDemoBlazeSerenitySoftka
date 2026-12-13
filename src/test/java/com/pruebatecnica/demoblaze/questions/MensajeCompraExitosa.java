package com.pruebatecnica.demoblaze.questions;

import com.pruebatecnica.demoblaze.ui.CartPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class MensajeCompraExitosa {

    public static Question<String> textoConfirmacion() {
        return actor -> {
            actor.attemptsTo(
                    WaitUntil.the(CartPage.MENSAJE_CONFIRMACION, isVisible()).forNoMoreThan(10).seconds()
            );
            return Text.of(CartPage.MENSAJE_CONFIRMACION).answeredBy(actor);
        };
    }
}