# Pruebas automáticas de Sauce Demo

[![Pruebas](https://github.com/aortben/saucedemo-selenium-tests/actions/workflows/tests.yml/badge.svg)](https://github.com/aortben/saucedemo-selenium-tests/actions/workflows/tests.yml)

Pruebas de extremo a extremo de [Sauce Demo](https://www.saucedemo.com), una tienda online creada para practicar testing. Hechas con Java 21, Selenium, JUnit y AssertJ.

## Qué se prueba

| Área | Casos | Ejemplos |
| --- | --- | --- |
| Inicio de sesión | 7 | Acceso válido, errores, usuario bloqueado, acceso sin sesión |
| Catálogo y carrito | 5 | Ordenación, imágenes, añadir y quitar productos |
| Compra | 5 | Pedido completo, cálculo del total, campos obligatorios |

## Errores encontrados

La web incluye un usuario con fallos a propósito, `problem_user`. Al ejecutar las mismas pruebas con él, la suite detecta 4 errores, descritos en el [informe de errores](docs/informe-de-errores.md).

## Cómo ejecutarlas

Hace falta Java 21, Maven y Chrome. Selenium descarga el driver si no lo encuentra.

```bash
mvn test                        # sin ventana
mvn test -Dheadless=false       # viendo el navegador
mvn test -Dtest=LoginTest       # solo una clase
mvn test -Duser=problem_user    # contra la versión con errores (fallan 8 pruebas)
```

Si una prueba falla, se guarda una captura en `target/screenshots`.

## Cómo está organizado

```
src/test/java/io/github/aortben/saucedemo
├── pages   una clase por página, con sus elementos y acciones
└── tests   los casos de prueba y sus comprobaciones
```

- **Page Object:** si cambia un botón de la web, se corrige en una sola clase.
- **Esperas explícitas:** se espera a cada elemento, sin pausas fijas.
- **Pruebas independientes:** cada una abre su propio navegador.
- **Integración continua:** GitHub Actions ejecuta la suite en cada cambio.
