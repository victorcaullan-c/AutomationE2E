# Proyecto de Automatización Web E2E

Este proyecto implementa automatización de pruebas End-to-End (E2E) sobre aplicaciones web

## Tecnologías Utilizadas

- **Java 17**
- **Maven**
- **Cucumber (BDD)**
- **JUnit**
- **Selenium**

---

## Estructura del Proyecto

├── src
│   ├── main
│   │   └── java
|   |       └── config
|   |       └── drivers
|   |       └── pages
|   |       └── steps
│   └── test
│   |    ├── java
│   |    │   └── runners              # Runners de Cucumber
│   |    └── resources
│   |        └── features             # Archivos .feature de Cucumber
|   |        └── testdata             # Archivo .json
|   └── target
|        └── cucumber-reports        # Reportes en .html
├── pom.xml                          # Archivo de configuración de Maven
└── README.md


## Ejecución de las Pruebas

1. Para la ejecuciones se agrego la clase RunnerTest, donde se inicia la ejecucion por @Tag,
   ya que cada escenario cuenta con su @tag en el archivo feature.

## Reportes Cucumber
1. Los reportes se generan despues de finaliza la ejecucion, en formato html. en la ruta 'target/cucumber-reports'.