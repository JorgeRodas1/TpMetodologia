package com.feria.modelos;

import com.feria.estrategias.DescuentoFeriaStrategy;
import com.feria.estrategias.EstrategiaDescuento;

public class Venta {

    public String idVenta;
    public String emprendedorId;
    public String productoNombre;
    public int cantidad;
    public double precioUnitario;
    public String fecha;
    public boolean pagoRealizado;
    // Estrategia inyectable para calcular totales con descuento sin modificar Venta (OCP)
   public EstrategiaDescuento estrategiaDescuento;

    public Venta(String idVenta, String empId, String prodNombre, int cant, double precioUnit, String fecha) {
        // Usa DescuentoFeriaStrategy por defecto para conservar la salida actual del sistema
      this(idVenta, empId, prodNombre, cant, precioUnit, fecha, new DescuentoFeriaStrategy());
   }

   // Constructor sobrecargado para asignar otra estrategia o inyectar un mock en tests
   public Venta(String idVenta, String empId, String prodNombre, int cant, double precioUnit, String fecha, EstrategiaDescuento estrategiaDescuento) {this.idVenta = idVenta;
        this.emprendedorId = empId;
        this.productoNombre = prodNombre;
        this.cantidad = cant;
        this.precioUnitario = precioUnit;
        this.fecha = fecha;
        this.pagoRealizado = false;
        this.estrategiaDescuento = estrategiaDescuento != null ? estrategiaDescuento : new DescuentoFeriaStrategy();
    
    }

    public double calcularTotalConDescuento() {
        double subtotal = (double)this.cantidad * this.precioUnitario;
      // Delega el cálculo en la estrategia configurada
      return this.estrategiaDescuento.calcularTotal(this, subtotal);
    }

    public void registrarPagoYActualizarStock(Producto p) {
        this.pagoRealizado = true;
        if (p != null) {
            p.stock = p.stock - this.cantidad;
        }
        System.out.println("Pago registrado y stock actualizado");
    }

    public String generarRecibo() {
        String recibo = "=== RECIBO DE VENTA ===\n";
        recibo += "Venta ID: " + idVenta + "\n";
        recibo += "Fecha: " + fecha + "\n";
        recibo += "Producto: " + productoNombre + "\n";
        recibo += "Cantidad: " + cantidad + "\n";
        recibo += "Precio unitario: $" + precioUnitario + "\n";
        recibo += "Total con descuentos: $" + calcularTotalConDescuento() + "\n";
        recibo += "Pago: " + (pagoRealizado ? "Realizado" : "Pendiente") + "\n";
        return recibo;
    }
}