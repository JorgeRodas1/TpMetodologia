package com.feria.servicios;

import static org.junit.jupiter.api.Assertions.*;

import com.feria.modelos.Producto;
import org.junit.jupiter.api.Test;

class GestorFeriaTest {

   @Test
   void contarProductosSinStock_cuentaSoloProductosConStockCero() {
      GestorFeria gestor = new GestorFeria();
      gestor.productos.add(new Producto("Mate", 2500.0, 0, "artesania", "E1"));
      gestor.productos.add(new Producto("Termo", 8000.0, 4, "artesania", "E1"));
      gestor.productos.add(new Producto("Bombilla", 1500.0, 0, "artesania", "E2"));

      int sinStock = gestor.contarProductosSinStock();

      assertEquals(2, sinStock);
   }
}