# Proyecto de Automatización Web E2E

Este proyecto implementa automatización de pruebas End-to-End (E2E) sobre aplicaciones web

## Tecnologías Utilizadas

- **Java 17**
- **Maven 3.11.0**
- **Cucumber 7.18.1 (BDD)**
- **JUnit 4.13.2**
- **Selenium  4.43.0**

---

## Estructura del Proyecto
├── reports
|    └── cucumber-reports
|         └── cucumber.html        # Reportes en .html
├── src
│   ├── main
│   │   └── java
|   |       └── config
|   |       └── drivers
|   |       └── pages
|   |       └── steps
│   └── test
│        ├── java
│        │   └── runners              # Runners de Cucumber
│        └── resources
│            └── features             # Archivos .feature de Cucumber
|            └── testdata             # Archivo .json
├── pom.xml                          # Archivo de configuración de Maven
├── conclusion.md
└── README.md


## Ejecución de las Pruebas

1. Para la ejecuciones se agrego la clase RunnerTest, donde se inicia la ejecucion por @Tag,
   ya que cada escenario cuenta con su @tag en el archivo feature.

## Reportes Cucumber
1. Los reportes se generan despues de finaliza la ejecucion, en formato html. en la ruta 'reports\cucumber-reports'.