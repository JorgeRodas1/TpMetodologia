package com.feria.servicios;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

import com.feria.modelos.Producto;
import org.junit.jupiter.api.Test;

class GestorFeriaTest {

    private GestorFeria gestor;

   @BeforeEach
   void setUp() {
      gestor = new GestorFeria();
   }

   @Test
   void contarProductosSinStock_cuentaSoloProductosConStockCero() {
      
      gestor.productos.add(new Producto("Mate", 2500.0, 0, "artesania", "E1"));
      gestor.productos.add(new Producto("Termo", 8000.0, 4, "artesania", "E1"));
      gestor.productos.add(new Producto("Bombilla", 1500.0, 0, "artesania", "E2"));

      int sinStock = gestor.contarProductosSinStock();

      assertEquals(2, sinStock);
   }
      @Test
   void contarProductosSinStock_sinProductosAgotadosDevuelveCero() {
      gestor.productos.add(new Producto("Mate", 2500.0, 3, "artesania", "E1"));
      gestor.productos.add(new Producto("Bombilla", 1500.0, 1, "artesania", "E2"));

      assertEquals(0, gestor.contarProductosSinStock());
   }
}