package com.feria.modelos;

import java.util.ArrayList;
import java.util.List;

public class Emprendedor {
   public String nombre;
   public String id;
   public String telefono;
   public String email;
   public String categoria;
   public List<Producto> productos;

   public Emprendedor(String nombre, String id, String telefono, String email, String categoria) {
      this.nombre = nombre;
      this.id = id;
      this.telefono = telefono;
      this.email = email;
      this.categoria = categoria;
      this.productos = new ArrayList<>();
   }

   public String mostrarInfoYValidar() {
      String info = "Emprendedor: " + this.nombre + "\n";
      info = info + "ID: " + this.id + "\n";
      info = info + "Contacto: " + this.telefono + " | " + this.email + "\n";
      info = info + "Categoría: " + this.categoria + "\n";
      if (this.nombre == null || this.nombre.length() < 2) {
         info = info + "⚠️ NOMBRE DEMASIADO CORTO\n";
      }

      if (this.email == null || !this.email.contains("@")) {
         info = info + "⚠️ EMAIL INVÁLIDO\n";
      }

      if (this.categoria == null || !this.categoria.equals("comida") && !this.categoria.equals("artesania") && !this.categoria.equals("tecnologia") && !this.categoria.equals("ropa")) {
         info = info + "⚠️ CATEGORÍA DESCONOCIDA\n";
      }

      info = info + "Productos:\n";

      for (Producto p : this.productos) {
         info = info + "  - " + p.nombre + " ($" + p.precio + ")\n";
      }

      return info;
   }

   public boolean validarCompleto() {
      boolean valido = true;
      if (this.nombre == null || this.nombre.length() < 2) {
         valido = false;
      }

      if (this.email == null || !this.email.contains("@")) {
         valido = false;
      }

      if (this.categoria == null || !this.categoria.equals("comida") && !this.categoria.equals("artesania") && !this.categoria.equals("tecnologia") && !this.categoria.equals("ropa")) {
         valido = false;
      }

      return valido;
   }

   public String getNombre() {
      return this.nombre;
   }

   public void agregarProducto(Producto p) {
      this.productos.add(p);
   }

   public int calcularValorTotalStock() {
      int total = 0;

      for (Producto p : this.productos) {
         total = (int) ((double) total + p.precio * (double) p.stock);
      }

      return total;
   }
}