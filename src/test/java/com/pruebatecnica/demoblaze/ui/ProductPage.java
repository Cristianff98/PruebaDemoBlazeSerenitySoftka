package com.pruebatecnica.demoblaze.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ProductPage {

    public static final Target BTN_ADD_TO_CART = Target.the("boton Add to cart")
            .located(By.xpath("//a[normalize-space()='Add to cart']"));
}