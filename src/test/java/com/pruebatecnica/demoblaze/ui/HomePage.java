package com.pruebatecnica.demoblaze.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class HomePage {

    public static final Target LINK_HOME = Target.the("enlace Home del menu principal")
            .located(By.xpath("//a[contains(text(),'Home')]"));

    public static final Target LINK_CART = Target.the("enlace Cart del menu principal")
            .located(By.id("cartur"));

    public static Target productoPorNombre(String nombreProducto) {
        return Target.the("tarjeta del producto " + nombreProducto)
                .located(By.xpath("//a[@class='hrefch' and normalize-space()='" + nombreProducto + "']"));
    }
}
