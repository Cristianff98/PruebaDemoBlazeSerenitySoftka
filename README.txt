Prueba E2E de compra en Demoblaze

Este proyecto automatiza con Serenity BDD y Cucumber una compra en
https://www.demoblaze.com/. El escenario agrega dos productos al carrito,
comprueba que estén allí, completa los datos de compra y valida el mensaje
de confirmación.

Requisitos

- Windows y PowerShell.
- JDK 25 instalado y disponible en JAVA_HOME y PATH.
- Google Chrome instalado.
- Conexión a Internet para acceder a Demoblaze y descargar dependencias si
  hace falta.

Verifica la versión de Java desde PowerShell:

    java -version

Debe mostrar Java 25. El proyecto incluye Maven Wrapper, así que no es
necesario instalar Maven por separado.

Pasos para ejecutar

1. Clona el repositorio y abre PowerShell en la carpeta raíz del proyecto:

   https://github.com/Cristianff98/PruebaDemoBlazeSerenitySoftka

2. Ejecuta las pruebas y genera el reporte de Serenity:

    .\mvnw.cmd clean verify

3. Al finalizar, abre el reporte HTML:

    Start-Process .\target\site\serenity\index.html

El reporte también queda en:

    target\site\serenity\index.html

El comando clean test ejecuta las pruebas, pero no genera el reporte HTML
agregado de Serenity; para obtenerlo, usa clean verify.

El navegador se abre de forma visible. El modo headless está comentado en
src\test\resources\serenity.conf.

Datos de prueba

Los productos y los datos del formulario están en:

    src\test\resources\features\compra_demoblaze.feature

Puedes modificar allí el nombre, país, ciudad, número de tarjeta, mes y año
usados por el escenario. Son datos de prueba; no se realiza un pago real.

Notas

- La prueba usa el sitio Demoblaze real, por lo que requiere Internet.
- El tiempo de ejecución depende de la respuesta del sitio.
- Las esperas del navegador son por estado del elemento y tienen un límite;
  no son pausas fijas.
- La carpeta target se genera al ejecutar Maven y no se versiona en Git.
  Cada persona puede generar su propio reporte con clean verify.
