# Conclusión del Proyecto de Automatización Web E2E

En este proyecto se utilizó la página **SauceDemo.com** como entorno de pruebas para desarrollar y ejecutar casos de automatización de pruebas funcionales. Los escenarios implementados abarcan:

- **Validación del login de usuario**
- **Selección y compra de productos**
- **Gestión del carrito de compras**
- **Llenado de formularios para completar el flujo de compra**

## Tecnologías Utilizadas

El desarrollo se realizó utilizando las siguientes tecnologías y versiones, según lo especificado en el archivo `pom.xml`:

| Tecnología   | Versión     |
|--------------|-------------|
| Java         | 17          |
| Maven        | 3.x+ (compiler plugin 3.11.0, surefire plugin 3.2.5) |
| Selenium     | 4.43.0      |
| Cucumber     | 7.18.1      |
| Gherkin      | Transitiva de Cucumber 7.18.1 |
| JUnit        | 4.13.2      |

## Arquitectura y Ventajas

- La arquitectura del proyecto está orientada a la **mantenibilidad** y **escalabilidad** en la automatización de pruebas.
- Se empleó **Java 17** como lenguaje base, gestionando todo el ciclo de vida del proyecto con **Apache Maven**.
- **Selenium** fue utilizado para la automatización de la interacción con la interfaz web.
- **Cucumber** y **Gherkin** permitieron la definición de escenarios de prueba en lenguaje natural, siguiendo el enfoque BDD (*Behavior Driven Development*).
- **JUnit** facilitó la implementación y ejecución estructurada de los casos de prueba.

## Resumen

Este enfoque ha permitido validar de manera eficiente los procesos principales de login y compra en **SauceDemo.com**, garantizando así la calidad y robustez del flujo de usuario final en la aplicación web.

---
