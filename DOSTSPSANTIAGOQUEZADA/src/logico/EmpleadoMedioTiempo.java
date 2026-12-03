package logico;

public class EmpleadoMedioTiempo extends Empleado {

   private int horasTrabajadas;
   private double tarifaPorHora;

   public EmpleadoMedioTiempo(String identificador, String nombre, int horasTrabajadas, double tarifaPorHora) {
      super(identificador, nombre);
      this.horasTrabajadas = horasTrabajadas;
      this.tarifaPorHora = tarifaPorHora;
   }
   public int getHorasTrabajadas() {
      return horasTrabajadas;
   }
   public double getTarifaPorHora() {
      return tarifaPorHora;
   }
   public void setHorasTrabajadas(int horasTrabajadas) {
      this.horasTrabajadas = horasTrabajadas;
   }
   public void setTarifaPorHora(double tarifaPorHora) {
      this.tarifaPorHora = tarifaPorHora;
   }
   public double calcularPago() {

      if (horasTrabajadas <=100) {
         return horasTrabajadas*tarifaPorHora;
      } else {
         return(100 *tarifaPorHora) +
                (horasTrabajadas -100) * tarifaPorHora * 1.5;
      }
   }
}