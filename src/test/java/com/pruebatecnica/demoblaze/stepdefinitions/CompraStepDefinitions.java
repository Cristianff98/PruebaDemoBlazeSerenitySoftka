package com.pruebatecnica.demoblaze.stepdefinitions;

import com.pruebatecnica.demoblaze.questions.MensajeCompraExitosa;
import com.pruebatecnica.demoblaze.tasks.AgregarProducto;
import com.pruebatecnica.demoblaze.tasks.CompletarCompra;
import com.pruebatecnica.demoblaze.ui.CartPage;
import com.pruebatecnica.demoblaze.ui.HomePage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CompraStepDefinitions {

    private String primerProducto;
    private String segundoProducto;

    @Before
    public void prepararEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("que el cliente ingresa a la tienda virtual Demoblaze")
    public void ingresarATienda() {
        theActorCalled("Cliente").attemptsTo(
                Open.browserOn().thePageNamed("webdriver.base.url")
        );
    }

    @Cuando("agrega los productos {string} y {string} al carrito")
    public void agregarProductos(String producto1, String producto2) {
        this.primerProducto = producto1;
        this.segundoProducto = producto2;

        theActorInTheSpotlight().attemptsTo(
                AgregarProducto.llamado(producto1),
                AgregarProducto.llamado(producto2)
        );
    }

    @Y("visualiza el carrito de compras verificando los productos agregados")
    public void visualizarCarrito() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(HomePage.LINK_CART),
                WaitUntil.the(CartPage.productoEnCarrito(primerProducto), isVisible()).forNoMoreThan(20).seconds(),
                WaitUntil.the(CartPage.productoEnCarrito(segundoProducto), isVisible()).forNoMoreThan(20).seconds()
        );
    }

    @Y("completa el formulario de compra con sus datos de envío y pago")
    public void completarFormulario(DataTable tablaDatos) {
        Map<String, String> datos = tablaDatos.asMaps(String.class, String.class).get(0);
        theActorInTheSpotlight().attemptsTo(
                CompletarCompra.conDatos(datos)
        );
    }

    @Entonces("debería ver el mensaje de confirmación {string}")
    public void validarConfirmacion(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeCompraExitosa.textoConfirmacion()).isEqualTo(mensajeEsperado)
        );
    }
}