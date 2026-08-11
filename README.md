# Reto del Laboratorio — Testing con JUnit 5

Proyecto Maven que implementa y prueba `Calificaciones.calcularPromedio()` y
`Calificaciones.estaAprobado()`.

## Estructura

```
src/main/java/com/valery/testing/Calificaciones.java   -> lógica
src/test/java/com/valery/testing/CalificacionesTest.java -> pruebas JUnit 5
pom.xml                                                  -> configuración Maven
```

## Casos de prueba cubiertos

**calcularPromedio()**
| Notas          | Esperado |
|----------------|----------|
| 15, 14, 16     | 15       |
| 10, 12, 14     | 12       |
| 20, 18, 16     | 18       |
| 14, 12, 13     | 13.0 (caso extra) |

**estaAprobado()**
| Promedio | Esperado |
|----------|----------|
| 15       | true     |
| 13       | true (límite) |
| 12       | false    |
| 05       | false    |
| 12.99    | false (caso extra, borde justo debajo del límite) |

### Octavo caso agregado (reto)

`estaAprobado(12.99)` → se agregó porque los casos originales solo prueban
valores redondos o exactamente en el límite (13). Falta cubrir el valor
inmediatamente por debajo del límite, que es el caso más propenso a errores
"off-by-one" (por ejemplo si alguien cambia `>=` por `>` en la condición).

## Comandos

Requisitos: Java 17+ y Maven instalados (`java -version`, `mvn -version`).

```bash
# Compilar el proyecto
mvn compile

# Ejecutar todas las pruebas
mvn test

# Ejecutar una sola clase de prueba
mvn -Dtest=CalificacionesTest test

# Ejecutar un solo método de prueba
mvn -Dtest=CalificacionesTest#estaAprobado_promedio13_esTrue test

# Ver reporte de pruebas (HTML/TXT) generado por Surefire
# se genera en: target/surefire-reports/

# Limpiar el proyecto (borra target/)
mvn clean

# Limpiar + compilar + probar en un solo paso
mvn clean test
```

## Sin Maven instalado

Si no tienes Maven, puedes compilar y correr con `javac`/`java` directo,
pero para JUnit 5 es mucho más simple usar Maven o abrir el proyecto en
IntelliJ IDEA (que trae Maven embebido) y correr los tests con el botón
▶️ verde al lado de cada método o clase de prueba.
