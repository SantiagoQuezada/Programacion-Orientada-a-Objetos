package logico; 

public class EmpleadoTiempoCompleto extends Empleado {

   private double salarioMensual;
   private double bonoAnual;

   public EmpleadoTiempoCompleto(String identificador, String nombre, double salarioMensual, double bonoAnual) {
      super(identificador,nombre);
      this.salarioMensual=salarioMensual;
      this.bonoAnual=bonoAnual;
   }

   public double getSalarioMensual() {
      return salarioMensual;
   }
   public double getBonoAnual() {
      return bonoAnual;
   }
   public void setSalarioMensual(double salarioMensual) 
   {
      this.salarioMensual=salarioMensual;
   }
   public void setBonoAnual(double bonoAnual) {
      this.bonoAnual=bonoAnual;
   }
   
   public double calcularPago() {
      return salarioMensual +(salarioMensual *bonoAnual/12);
   }
}