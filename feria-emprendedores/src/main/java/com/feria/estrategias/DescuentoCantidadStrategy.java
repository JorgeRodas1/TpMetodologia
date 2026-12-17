package com.feria.estrategias;

import com.feria.modelos.Venta;

/**
 * Estrategia concreta por volumen/cantidad: aplica un 10% de descuento
 * cuando la venta supera las 10 unidades del producto.
 */
public class DescuentoCantidadStrategy implements EstrategiaDescuento {
   private static final int CANTIDAD_MINIMA = 10;
   private static final double FACTOR_DESCUENTO = 0.90; // 10% de descuento

   public DescuentoCantidadStrategy() {
   }

   @Override
   public double calcularTotal(Venta venta, double subtotal) {
      // Solo aplica el descuento si existe la venta y la cantidad supera el umbral
      if (venta != null && venta.cantidad > CANTIDAD_MINIMA) {
         return subtotal * FACTOR_DESCUENTO;
      }
      return subtotal;
   }
}