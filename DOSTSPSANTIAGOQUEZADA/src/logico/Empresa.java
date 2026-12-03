package logico; 

import java.util.ArrayList;
import java.util.List;

public class Empresa {

   private List<Empleado> empleados;
   
   public Empresa() {
      empleados = new ArrayList<>();
   }

   public void agregarEmpleado(Empleado empleado) {
      empleados.add(empleado);
   }

   public double calcularNominaTotal() {
      double total = 0;

      for (Empleado empleado : empleados) {
         total += empleado.calcularPago();
      }
      return total;
   }

   public int contarMedioTiempoMas100Horas() {
      int contador = 0;

      for (Empleado empleado : empleados) {
         if (empleado instanceof EmpleadoMedioTiempo) {
            EmpleadoMedioTiempo em = (EmpleadoMedioTiempo) empleado;

            if (em.getHorasTrabajadas() > 100) {
               contador++;
            }
         }
      }
      return contador;
   }
   public int contarContratistasAltoRendimiento() {
      int contador = 0;
      for (Empleado empleado : empleados) {
         if (empleado instanceof Contratista) {
            Contratista contra = (Contratista) empleado;

            if (contra.getNumeroProyectos() > 3) {
               contador++;
            }
         }
      }
      return contador;
   }

   public List<Empleado> empleadosQueMasGanan() {
      
	  List<Empleado> mejores = new ArrayList<>();
      double max = 0;

      for (Empleado empleado : empleados) {
         double pago = empleado.calcularPago();

         if (pago > max) {
            max = pago;
            mejores.clear();
            mejores.add(empleado);
         } else if (pago == max) {
            mejores.add(empleado);
         }
      }
      return mejores;
   }
}