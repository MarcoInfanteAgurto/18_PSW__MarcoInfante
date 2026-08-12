# Explicación del 5.° Caso de Prueba (Método de Descuentos)

Para asegurar la robustez de la lógica de descuentos sin repetir los casos típicos de otros compañeros, decidí diseñar un caso de prueba enfocado en la **precisión con valores decimales reales (centavos)**.

## Detalle del Caso de Prueba 5
* **Precio del producto (con centavos):** `79.90` (un precio comercial muy común)
* **Descuento a aplicar:** `15.0%`
* **Resultado Esperado:** `67.915`

---

## ¿Por qué decidí probar este caso? (Justificación Técnica)

1. **Validación de Precisión de Punto Flotante (`double`):**
   Los computadores representan los números con decimales mediante el estándar IEEE 754. Operaciones sencillas con tipos de datos `double` en Java a veces sufren de ligeras pérdidas de precisión (por ejemplo, `79.9 * 0.15` podría resultar en un número como `11.985000000000001` en lugar de `11.985` exactos). Probar este caso específico valida que la fórmula reste de manera precisa los centavos sin fallar por micro-diferencias decimales en el assert.

2. **Cálculo de Descuento Fraccionario:**
   El cálculo manual es:
   $$Descuento = 79.90 \times \frac{15}{100} = 11.985$$
   $$Precio Final = 79.90 - 11.985 = 67.915$$
   Este caso nos obliga a verificar que el método no redondee internamente de forma prematura a dos decimales (`67.92` o `67.91`), sino que devuelva el valor numérico exacto de la operación aritmética.

3. **Escenario de Negocio Real:**
   En tiendas reales, los precios no siempre son redondos (`100`, `200`, `500`) y las tasas de descuento pueden generar valores con más de dos decimales antes del redondeo final de caja.

---

## Resultados Obtenidos
Al ejecutar la suite de pruebas unitarias mediante Maven, el test pasó de forma satisfactoria:

```bash
[INFO] Running com.valery.testing.DescuentosTest
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.029 s -- in com.valery.testing.DescuentosTest
[INFO] BUILD SUCCESS
```

Esto confirma que el método `calcularPrecioFinal` calcula y preserva correctamente la precisión del punto flotante en casos comerciales con centavos.
