# Informe de errores

Errores detectados al ejecutar la suite con `problem_user`, el usuario que Sauce Demo ofrece con fallos a propósito.

- **Fecha:** 28/12/2026
- **Entorno:** Windows 11, Chrome en modo headless
- **Resultado:** 8 de las 17 pruebas fallan, por 4 errores distintos
- **Comando:** `mvn test -Duser=problem_user`

Las severidades son una valoración propia según el efecto sobre la compra.

## 1. No se puede completar la compra

- **Severidad:** crítica
- **Pasos:** añadir un producto, abrir el carrito, pulsar *Checkout* y rellenar nombre, apellido y código postal.
- **Esperado:** cada campo conserva su valor y se pasa al resumen.
- **Obtenido:** lo que se escribe en el apellido acaba en el nombre. El apellido queda vacío y aparece `Last Name is required`.
- **Pruebas:** `completesOrder`, `totalAddsUp` y dos casos de `customerDataIsRequired`

![Formulario con el apellido vacío](img/compra-problem-user.png)

## 2. No se puede quitar un producto desde el catálogo

- **Severidad:** alta
- **Pasos:** añadir *Sauce Labs Backpack* y pulsar *Remove*.
- **Esperado:** el carrito queda vacío.
- **Obtenido:** el contador sigue en 1 y el botón sigue mostrando *Remove*.
- **Prueba:** `removedProductLeavesCart`

## 3. La ordenación no hace nada

- **Severidad:** media
- **Pasos:** elegir *Name (Z to A)* o *Price (low to high)*.
- **Esperado:** los productos cambian de orden.
- **Obtenido:** el catálogo sigue en el orden inicial.
- **Pruebas:** `sortsByNameDescending` y `sortsByPriceAscending`

## 4. Todos los productos muestran la misma imagen

- **Severidad:** media
- **Pasos:** entrar en el catálogo.
- **Esperado:** cada producto tiene su foto.
- **Obtenido:** los seis usan la misma imagen, `sl-404`.
- **Prueba:** `productsHaveDifferentImages`

![Catálogo con la misma imagen en todos los productos](img/catalogo-problem-user.png)
