package com.feria.estrategias;

import com.feria.modelos.Venta;

/**
 * Estrategia concreta por monto: aplica un 5% de descuento cuando
 * el importe supera los $5000.0.
 */
public class DescuentoMontoMinimoStrategy implements EstrategiaDescuento {
   private static final double MONTO_MINIMO = 5000.0;
   private static final double FACTOR_DESCUENTO = 0.95; // 5% de descuento

   @Override
   public double calcularTotal(Venta venta, double subtotal) {
      // Aplica la rebaja únicamente si el monto supera el mínimo configurado
      if (subtotal > MONTO_MINIMO) {
         return subtotal * FACTOR_DESCUENTO;
      }
      return subtotal;
   }
}