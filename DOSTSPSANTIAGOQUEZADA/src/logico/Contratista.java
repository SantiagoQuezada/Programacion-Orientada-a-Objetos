package logico;

public class Contratista extends Empleado {


   private double tarifaPorProyecto;
   private int numeroProyectos;

   public Contratista(String identificador, String nombre, double tarifaPorProyecto, int numeroProyectos) {
      super(identificador, nombre);
      this.tarifaPorProyecto = tarifaPorProyecto;
      this.numeroProyectos = numeroProyectos;
   }

   public double getTarifaPorProyecto() {
      return tarifaPorProyecto;
   }
   
   public int getNumeroProyectos() {
      return numeroProyectos;
   }
   
   public void setTarifaPorProyecto(double tarifaPorProyecto) {
      this.tarifaPorProyecto = tarifaPorProyecto;
   }

   public void setNumeroProyectos(int numeroProyectos) {
      this.numeroProyectos = numeroProyectos;
   }
   public double calcularPago() {
      double pago = tarifaPorProyecto * numeroProyectos;

      if (numeroProyectos > 3) {
         pago += 200;
      }

      return pago;
   }
   
 
}