package logico;

import java.util.ArrayList;

public class Cliente {

   private String id;
   private String cedula; 
   private String nombre;
   private String direccion;
   private ArrayList<Prestamo> misPrestamos;
   private int cantPrestamosActivos;
   private boolean activo;

   public Cliente(String id, String cedula, String nombre, String direccion) {
      super();
      this.id = id;
      this.cedula = cedula;
      this.nombre = nombre;
      this.direccion = direccion;
      this.misPrestamos = new ArrayList<>();
      this.cantPrestamosActivos = 0;
      this.activo = true;
   }

   public String getId() {
      return id;
   }

   public void setId(String id) {
      this.id = id;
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

   public ArrayList<Prestamo> getMisPrestamos() {
      return misPrestamos;
   }

   public int getCantPrestamosActivos() {
      return cantPrestamosActivos;
   }

   public void insertarPrestamo(Prestamo prestamo) {
      misPrestamos.add(prestamo);
      cantPrestamosActivos++;
   }

   public void devolverPrestamo(Prestamo prestamo) {
      prestamo.setEstado(false);
      cantPrestamosActivos--;
   }

   public boolean isActivo() {
      return activo;
   }

   public void setActivo(boolean activo) {
      this.activo = activo;
   }
}