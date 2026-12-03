package logico;

import java.util.ArrayList;
import java.util.List;

public class Nomina {

   private List<Empleado> empleados;
   private double total;   
 
   public Nomina() {
      empleados = new ArrayList<>();
      total = 0;
   }
   public void agregarEmpleado(Empleado empleado) {
      empleados.add(empleado);
   }
   public void calcularNomina() {
      total = 0;
      for (Empleado empleado : empleados) {
         total += empleado.calcularPago();
      }
   }
   public double getTotal() {
      return total;
   }
}
