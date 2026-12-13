# language: es
Característica: Flujo de compra de productos en Demoblaze
  Como cliente de la tienda en línea Demoblaze
  Quiero agregar dos productos al carrito y completar el formulario de orden
  Para finalizar mi compra exitosamente

  Escenario: Compra exitosa de dos productos en Demoblaze
    Dado que el cliente ingresa a la tienda virtual Demoblaze
    Cuando agrega los productos "Samsung galaxy s6" y "Nokia lumia 1520" al carrito
    Y visualiza el carrito de compras verificando los productos agregados
    Y completa el formulario de compra con sus datos de envío y pago
      | nombre           | pais     | ciudad | tarjeta          | mes | anio |
      | Cristian TEST    | Colombia | Bogota | 1234567890123456 | 12  | 2028 |
    Entonces debería ver el mensaje de confirmación "Thank you for your purchase!"