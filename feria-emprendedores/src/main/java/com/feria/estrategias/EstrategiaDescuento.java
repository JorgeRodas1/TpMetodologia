package com.feria.estrategias;

import com.feria.modelos.Venta;

/**
 * Interfaz del patrón Strategy: define el contrato común para cualquier regla
 * o política de descuento aplicable sobre el subtotal de una venta.
 * Permite agregar nuevas promociones sin modificar la clase Venta (OCP).
 */
public interface EstrategiaDescuento {
   // Recibe la venta y su subtotal bruto, y devuelve el monto final con descuento aplicado
   double calcularTotal(Venta venta, double subtotal);
}