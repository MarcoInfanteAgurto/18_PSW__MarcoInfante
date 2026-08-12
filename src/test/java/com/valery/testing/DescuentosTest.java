package com.valery.testing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DescuentosTest {

    private Descuentos descuentos;

    @BeforeEach
    void setUp() {
        descuentos = new Descuentos();
    }

    @Test
    @DisplayName("Caso 1: Precio 100 con 10% de descuento -> 90.0")
    void calcularPrecioFinal_caso1_retorna90() {
        assertEquals(90.0, descuentos.calcularPrecioFinal(100, 10), 0.0001);
    }

    @Test
    @DisplayName("Caso 2: Precio 200 con 20% de descuento -> 160.0")
    void calcularPrecioFinal_caso2_retorna160() {
        assertEquals(160.0, descuentos.calcularPrecioFinal(200, 20), 0.0001);
    }

    @Test
    @DisplayName("Caso 3: Precio 50 con 0% de descuento -> 50.0")
    void calcularPrecioFinal_caso3_retorna50() {
        assertEquals(50.0, descuentos.calcularPrecioFinal(50, 0), 0.0001);
    }

    @Test
    @DisplayName("Caso 4: Precio 500 con 50% de descuento -> 250.0")
    void calcularPrecioFinal_caso4_retorna250() {
        assertEquals(250.0, descuentos.calcularPrecioFinal(500, 50), 0.0001);
    }

    @Test
    @DisplayName("Caso 5 (Adicional): Precio con decimales (79.90) y descuento del 15% -> 67.915")
    void calcularPrecioFinal_caso5_precioDecimalConDescuento_retornaSesentaYSietePuntoNueveQuince() {
        assertEquals(67.915, descuentos.calcularPrecioFinal(79.90, 15), 0.0001);
    }
}
