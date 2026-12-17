package com.feria.utils;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ValidadoresTest {

   // Casos límite para emailValido: null, sin '@', muy corto, justo en límite (5 chars) y válido
   @Test
   void emailValido_casosLimite() {
      assertFalse(Validadores.emailValido(null));
      assertFalse(Validadores.emailValido("sinarroba.com"));
  
      assertFalse(Validadores.emailValido("a@b"));   // longitud 3 < 5 -> inválido
      assertTrue(Validadores.emailValido("a@b.c"));  // longitud exacta 5 y contiene '@' -> válido
   }

   // Casos límite para nombreValido: null, vacío, 1 carácter (inválido) y 2 caracteres (válido)
   @Test
   void nombreValido_casosLimite() {
      assertFalse(Validadores.nombreValido(null));
      assertFalse(Validadores.nombreValido(""));
      assertFalse(Validadores.nombreValido("A"));  // longitud 1 < 2 -> inválido
      assertTrue(Validadores.nombreValido("Ana")); // longitud >= 2 -> válido
   }

   // Casos límite para validarPrecioStock: precio 0, precio negativo, stock 0 (válido) y stock negativo
   @Test
   void validarPrecioStock_casosLimite() {
      assertFalse(Validadores.validarPrecioStock(0.0, 10));
      assertFalse(Validadores.validarPrecioStock(-100.0, 10));
      assertTrue(Validadores.validarPrecioStock(500.0, 0));   // stock 0 es borde permitido
      assertFalse(Validadores.validarPrecioStock(500.0, -1)); // stock negativo inválido
   }
}