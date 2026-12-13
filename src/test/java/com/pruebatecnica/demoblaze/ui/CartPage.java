package com.pruebatecnica.demoblaze.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CartPage {

    public static final Target FILAS_PRODUCTOS_CARRITO = Target.the("filas de productos en la tabla del carrito")
            .located(By.cssSelector("#tbodyid > tr"));

    public static Target productoEnCarrito(String nombreProducto) {
        return Target.the("producto " + nombreProducto + " en el carrito")
                .located(By.xpath("//tbody[@id='tbodyid']//td[normalize-space()='" + nombreProducto + "']"));
    }

    public static final Target BTN_PLACE_ORDER = Target.the("boton Place Order")
            .located(By.xpath("//button[normalize-space()='Place Order']"));

    // Campos del modal Place Order
    public static final Target INPUT_NAME = Target.the("campo Name")
            .located(By.id("name"));

    public static final Target INPUT_COUNTRY = Target.the("campo Country")
            .located(By.id("country"));

    public static final Target INPUT_CITY = Target.the("campo City")
            .located(By.id("city"));

    public static final Target INPUT_CARD = Target.the("campo Credit card")
            .located(By.id("card"));

    public static final Target INPUT_MONTH = Target.the("campo Month")
            .located(By.id("month"));

    public static final Target INPUT_YEAR = Target.the("campo Year")
            .located(By.id("year"));

    public static final Target BTN_PURCHASE = Target.the("boton Purchase")
            .located(By.xpath("//button[normalize-space()='Purchase']"));

    // Modal de confirmacion final (SweetAlert)
    public static final Target MENSAJE_CONFIRMACION = Target.the("mensaje de confirmacion de compra")
            .located(By.cssSelector(".sweet-alert h2"));

}