package com.feria.utils;

import com.feria.modelos.Emprendedor;

public class Validadores {
   // Constantes centralizadas para evitar números y textos mágicos repetidos
   private static final int LONGITUD_MINIMA_NOMBRE = 2;
   private static final int LONGITUD_MINIMA_EMAIL = 5;
  private static final int LONGITUD_MINIMA_TELEFONO = 8;
  private static final String[] CATEGORIAS_PERMITIDAS = {
      "comida", "artesania", "tecnologia", "ropa"
   };
   public Validadores() {
   }

   // Nuevo método para reutilizar la validación de nombre en todo el sistema
   public static boolean nombreValido(String nombre) {
      return nombre != null && nombre.length() >= LONGITUD_MINIMA_NOMBRE;
   }

   public static boolean emailValido(String email) {
      if (email == null) {
         return false;
      } else if (!email.contains("@")) {
         return false;
      } else {
         return email.length() >= LONGITUD_MINIMA_EMAIL; // Usa constante en vez de 5
      }
   }

   public static boolean telefonoValido(String telefono) {
      if (telefono == null) {
         return false;
      } else {
         return telefono.length() >= LONGITUD_MINIMA_TELEFONO; // Usa constante en vez de 8
      }
   }

   public static boolean validarPrecioStock(double precio, int stock) {
      if (precio <= 0.0) {
         return false;
      } else {
         return stock >= 0;
      }
   }

   public static boolean validarEmprendedorCompleto(Emprendedor emprendedor) {
      if (emprendedor == null) {
         return false;
      }
      // Delega cada regla a su validador específico (SRP)
      return nombreValido(emprendedor.nombre)
         && emailValido(emprendedor.email)
         && telefonoValido(emprendedor.telefono)
         && categoriaPermitida(emprendedor.categoria);
   }

   public static boolean categoriaPermitida(String categoria) {
      if (categoria == null) { // Evita NullPointerException si llega null
         return false;
      }
      for (String permitida : CATEGORIAS_PERMITIDAS) {
         if (permitida.equals(categoria)) {
            return true;
         }
      }

      return false;
   }
}