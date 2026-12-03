package logico;

import java.util.ArrayList;

public class Cliente {

   private String cedula;
   private String nombre;
   private String direccion;
   private String telefono;
   private double puntosFidelidad;
   private ArrayList<Renta> historialRentas;

   public Cliente(String cedula, String nombre, String direccion, String telefono) {
      this.cedula = cedula;
      this.nombre = nombre;
      this.direccion = direccion;
      this.telefono = telefono;
      this.puntosFidelidad = 0;
      this.historialRentas = new ArrayList<>();
   }

   public String getCedula() {
      return cedula;
   }

   public void setCedula(String cedula) {
      this.cedula = cedula;
   }

   public String getNombre() {
      return nombre;
   }

   public void setNombre(String nombre) {
      this.nombre = nombre;
   }

   public String getDireccion() {
      return direccion;
   }

   public void setDireccion(String direccion) {
      this.direccion = direccion;
   }

   public String getTelefono() {
      return telefono;
   }

   public void setTelefono(String telefono) {
      this.telefono = telefono;
   }

   public double getPuntosFidelidad() {
      return puntosFidelidad;
   }

   public ArrayList<Renta> getHistorialRentas() {
      
	   return historialRentas;
   }
  
   public void acumularPuntos(double montoPagado) {
      
	   puntosFidelidad += montoPagado * 0.10;
   }

   public void agregarRenta(Renta renta) {
      
	   historialRentas.add(renta);
   }
}

	