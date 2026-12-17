package com.feria.modelos;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.feria.estrategias.DescuentoCantidadStrategy;
import com.feria.estrategias.DescuentoMontoMinimoStrategy;
import com.feria.estrategias.EstrategiaDescuento;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class VentaYDescuentosTest {

   @Mock
   private EstrategiaDescuento estrategiaMock;

   // Borde de cantidad: 10 no descuenta (> 10 sí), 11 aplica 10%
   @Test
   void descuentoCantidad_bordeEnDiez() {
      DescuentoCantidadStrategy estrategia = new DescuentoCantidadStrategy();
      Venta ventaDiez = new Venta("V1", "E1", "Empanadas", 10, 500.0, "2026-05-12");
      Venta ventaOnce = new Venta("V2", "E1", "Empanadas", 11, 500.0, "2026-05-12");

      assertEquals(5000.0, estrategia.calcularTotal(ventaDiez, 5000.0), 0.001);
      assertEquals(4950.0, estrategia.calcularTotal(ventaOnce, 5500.0), 0.001);
   }

   // Borde de monto: 5000.0 no descuenta (> 5000.0 sí), 5000.01 aplica 5%
   @Test
   void descuentoMontoMinimo_bordeEnCincoMil() {
      DescuentoMontoMinimoStrategy estrategia = new DescuentoMontoMinimoStrategy();
      Venta ventaDummy = new Venta("V3", "E1", "Collar", 1, 5000.0, "2026-05-12");

      assertEquals(5000.0, estrategia.calcularTotal(ventaDummy, 5000.0), 0.001);
      assertEquals(4750.0095, estrategia.calcularTotal(ventaDummy, 5000.01), 0.001);
   }

   // Uso de mock para aislar la estrategia y verificar delegación con el subtotal correcto
   @Test
   void calcularTotalConDescuento_delegaEnEstrategiaMockeada() {
      when(estrategiaMock.calcularTotal(any(Venta.class), eq(3000.0))).thenReturn(2700.0);

      Venta venta = new Venta("V4", "E1", "Torta", 3, 1000.0, "2026-05-12", estrategiaMock);
      double resultado = venta.calcularTotalConDescuento();

      assertEquals(2700.0, resultado, 0.001);
      verify(estrategiaMock, times(1)).calcularTotal(venta, 3000.0);
   }
}