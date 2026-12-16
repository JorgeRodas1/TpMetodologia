package com.feria.utils;

import com.feria.modelos.Emprendedor;

public class Validadores {
   public Validadores() {
   }

   public static boolean emailValido(String email) {
      if (email == null) {
         return false;
      } else if (!email.contains("@")) {
         return false;
      } else {
         return email.length() >= 5;
      }
   }

   public static boolean telefonoValido(String telefono) {
      if (telefono == null) {
         return false;
      } else {
         return telefono.length() >= 8;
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
      } else if (!emailValido(emprendedor.email)) {
         return false;
      } else if (!telefonoValido(emprendedor.telefono)) {
         return false;
      } else if (emprendedor.nombre != null && emprendedor.nombre.length() >= 2) {
         return emprendedor.categoria != null;
      } else {
         return false;
      }
   }

   public static boolean categoriaPermitida(String categoria) {
      String[] permitidas = new String[]{"comida", "artesania", "tecnologia", "ropa"};

      for (String c : permitidas) {
         if (c.equals(categoria)) {
            return true;
         }
      }

      return false;
   }
}