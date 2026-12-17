package com.feria.servicios;

import com.feria.modelos.Emprendedor;
import com.feria.modelos.Producto;
import com.feria.modelos.Venta;
import com.feria.utils.Validadores; // Reutiliza validaciones centralizadas
import java.util.ArrayList;
import java.util.List;

public class GestorFeria {
   public List<Emprendedor> emprendedores = new ArrayList<>();
   public List<Producto> productos = new ArrayList<>();
   public List<Venta> ventas = new ArrayList<>();

   public GestorFeria() {
   }

   public void registrarEmprendedorConProductos(String nombre, String id, String telefono, String email, String categoria, List<String> nombresProductos, List<Double> precios, List<Integer> stocks) {
      Emprendedor e = new Emprendedor(nombre, id, telefono, email, categoria);
     // Usa Validadores + salida temprana para bajar el anidamiento
      if (!Validadores.nombreValido(nombre)) {
          System.out.println("Error: nombre inválido");
         return;
      }

      if (!Validadores.emailValido(email)) {
         System.out.println("Error: email inválido");
         return;
       }

      for (int i = 0; i < nombresProductos.size(); ++i) {
         Producto p = new Producto(nombresProductos.get(i), precios.get(i), stocks.get(i), categoria, id);
         e.agregarProducto(p);
         this.productos.add(p);
      }

      this.emprendedores.add(e);
      System.out.println("Emprendedor registrado con " + nombresProductos.size() + " productos");
    }
   

   public void registrarVenta(String idVenta, String empId, String prodNombre, int cantidad, double precio, String fecha) {
      Producto productoEncontrado = null;

      for (Producto p : this.productos) {
         if (p.nombre.equals(prodNombre) && p.emprendedorId.equals(empId)) {
            productoEncontrado = p;
            break;
         }
      }

      if (productoEncontrado == null) {
         System.out.println("Producto no encontrado");
      } else if (productoEncontrado.stock < cantidad) {
         System.out.println("Stock insuficiente");
      } else {
         Venta v = new Venta(idVenta, empId, prodNombre, cantidad, precio, fecha);
         this.ventas.add(v);
         productoEncontrado.stock -= cantidad;
         System.out.println("Venta registrada. Nuevo stock: " + productoEncontrado.stock);
      }
   }

   public List<Emprendedor> getEmprendedoresConStockBajo() {
      List<Emprendedor> resultado = new ArrayList<>();

      for (Emprendedor e : this.emprendedores) {
         for (Producto p : e.productos) {
            if (p.hayStockBajo()) {
               resultado.add(e);
               break;
            }
         }
      }

      return resultado;
   }

   public void procesarVentasPendientesYCobrar() {
      double totalRecaudado = 0.0;

      for (Venta v : this.ventas) {
         if (!v.pagoRealizado) {
            double monto = v.calcularTotalConDescuento();
            totalRecaudado += monto;
            v.pagoRealizado = true;
            System.out.println("Cobrada venta " + v.idVenta + " por $" + monto);
         }
      }

      System.out.println("Total recaudado: $" + totalRecaudado);
   }

     // Cuenta los productos agotados (stock <= 0) para dar visibilidad rápida del inventario
   public int contarProductosSinStock() {
      if (this.productos == null || this.productos.isEmpty()) {
         return 0;
      }
      int contador = 0;
      for (Producto p : this.productos) {
                 // Un producto está sin stock si no tiene disponibilidad para al menos 1 unidad
         if (p != null && !p.tieneStockSuficiente(1)) {
            contador++;
         }
      }
      return contador;
   }
}