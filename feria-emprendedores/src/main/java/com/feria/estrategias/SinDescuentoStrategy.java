package com.feria.estrategias;

import com.feria.modelos.Venta;

/**
 * Estrategia concreta sin descuentos: devuelve el subtotal tal cual llega.
 * Útil cuando una venta no aplica promociones o para pruebas unitarias base.
 */
public class SinDescuentoStrategy implements EstrategiaDescuento {
   @Override
   public double calcularTotal(Venta venta, double subtotal) {
      // No se aplica ninguna rebaja; se conserva el subtotal original
      return subtotal;
   }
}