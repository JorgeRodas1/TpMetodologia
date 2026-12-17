package com.feria.estrategias;

import com.feria.modelos.Venta;

/**
 * Estrategia concreta compuesta para las reglas actuales de la feria:
 * 1) Aplica 10% de descuento si la cantidad es mayor a 10.
 * 2) Aplica 5% adicional si el total parcial supera los $5000.0.
 * Mantiene exactamente el mismo cálculo que tenía Venta originalmente.
 */
public class DescuentoFeriaStrategy implements EstrategiaDescuento {
   private static final int CANTIDAD_MINIMA = 10;
   private static final double FACTOR_CANTIDAD = 0.90; // 10% si cantidad > 10
   private static final double MONTO_MINIMO = 5000.0;
   private static final double FACTOR_MONTO = 0.95; // 5% adicional si supera $5000

   @Override
   public double calcularTotal(Venta venta, double subtotal) {
      double total = subtotal;

      // Primer descuento: por cantidad de unidades vendidas
      if (venta != null && venta.cantidad > CANTIDAD_MINIMA) {
         total *= FACTOR_CANTIDAD;
      }

      // Segundo descuento: por superar el umbral de monto acumulado
      if (total > MONTO_MINIMO) {
         total *= FACTOR_MONTO;
      }

      return total;
   }
}