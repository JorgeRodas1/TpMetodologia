package com.feria.modelos;
import com.feria.utils.Validadores; // Reutiliza las reglas centralizadas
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

   // Helpers privados para evitar repetir las mismas condiciones en dos métodos
   private boolean tieneNombreValido() {
      return Validadores.nombreValido(this.nombre);
   }

   private boolean tieneEmailValido() {
      return this.email != null && this.email.contains("@");
   }

   private boolean tieneCategoriaValida() {
      return Validadores.categoriaPermitida(this.categoria);
   }

   public String mostrarInfoYValidar() {
      String info = "Emprendedor: " + this.nombre + "\n";
      info = info + "ID: " + this.id + "\n";
      info = info + "Contacto: " + this.telefono + " | " + this.email + "\n";
      info = info + "Categoría: " + this.categoria + "\n";
      if (!tieneNombreValido()) { // Usa helper
         info = info + "⚠️ NOMBRE DEMASIADO CORTO\n";
      }

      if (!tieneEmailValido()) { // Usa helper
         info = info + "⚠️ EMAIL INVÁLIDO\n";
      }

     if (!tieneCategoriaValida()) { // Elimina cadena de .equals() repetida
         info = info + "⚠️ CATEGORÍA DESCONOCIDA\n";
      }

      info = info + "Productos:\n";

      for (Producto p : this.productos) {
         info = info + "  - " + p.nombre + " ($" + p.precio + ")\n";
      }

      return info;
   }

   public boolean validarCompleto() {
     // Reutiliza los mismos helpers sin duplicar lógica
      return tieneNombreValido() && tieneEmailValido() && tieneCategoriaValida();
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