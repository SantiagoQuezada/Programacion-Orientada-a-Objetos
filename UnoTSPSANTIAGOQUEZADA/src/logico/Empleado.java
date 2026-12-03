package logico;

public class Empleado {

   private String cedula;
   private String nombre;
   private String cargo;
   private double salarioBase;
   private double comisionTotal;
   
   
   private static final double porcentajeComision= 0.05;

   
   public Empleado(String cedula, String nombre, String cargo, double salarioBase) {
      this.cedula = cedula;
      this.nombre = nombre;
      this.cargo = cargo;
      this.salarioBase = salarioBase;
      this.comisionTotal = 0;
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

   public String getCargo() {
      return cargo;
   }

   public void setCargo(String cargo) {
      this.cargo = cargo;
   }

   public double getSalarioBase() {
      return salarioBase;
   }

   public void setSalarioBase(double salarioBase) {
      this.salarioBase = salarioBase;
   }

   public double getComisionTotal() {
      return comisionTotal;
   }

   public double getIngresoTotal() {
      return salarioBase + comisionTotal;
   }


   public void calcularComision(double montoTotal) {

	   comisionTotal += montoTotal * porcentajeComision;
   }
}
