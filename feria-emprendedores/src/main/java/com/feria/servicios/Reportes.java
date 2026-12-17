package com.feria.servicios;

import com.feria.modelos.Emprendedor;

import com.feria.modelos.Venta;

public class Reportes {
   public Reportes() {
   }

   public String generarReportePorCategoria(GestorFeria gestor, String categoria) {
      String reporte = "=== REPORTE DE EMPRENDEDORES - CATEGORÍA: " + categoria + " ===\n";

      for (Emprendedor e : gestor.emprendedores) {
         if (e.categoria.equals(categoria)) {
            reporte = reporte + e.mostrarInfoYValidar();
            reporte = reporte + "---\n";
         }
      }

      return reporte;
   }

   public String generarReportePorCategoriaAlternativo(GestorFeria gestor, String categoria) {
      String resultado = "REPORTE CATEGORIA " + categoria + "\n";

      for (Emprendedor e : gestor.emprendedores) {
         if (e.categoria.equals(categoria)) {
            resultado = resultado + e.getNombre() + "\n";
         }
      }

      return resultado;
   }

   public double calcularVentasTotales(GestorFeria gestor) {
      double total = 0.0;

      for (Venta v : gestor.ventas) {
         total += v.calcularTotalConDescuento();
      }

      return total;
   }

   public void imprimirResumenEjecutivo(GestorFeria gestor) {
      System.out.println("========== RESUMEN EJECUTIVO ==========");
      System.out.println("Total emprendedores: " + gestor.emprendedores.size());
      System.out.println("Total productos: " + gestor.productos.size());
      System.out.println("Total ventas: " + gestor.ventas.size());
      
      // Reutiliza calcularVentasTotales en vez de duplicar el cálculo
      double totalVentas = calcularVentasTotales(gestor);

      System.out.println("Total facturado: $" + totalVentas);
      
      // Reutiliza el método ya existente en GestorFeria en vez de duplicar el bucle
      int emprendedoresStockBajo = gestor.getEmprendedoresConStockBajo().size();

     

      System.out.println("Emprendedores con stock bajo: " + emprendedoresStockBajo);
      System.out.println("=======================================");
   }
}