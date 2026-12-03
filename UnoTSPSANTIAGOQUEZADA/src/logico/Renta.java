package logico;

public class Renta {

   private Cliente cliente;
   private Vehiculo vehiculo;
   private Empleado empleado;
   private int numeroDias;
   private double montoTotal;
   private double kmTableroInicio;
   

   public Renta(Cliente cliente, Vehiculo vehiculo, Empleado empleado, 
                int numeroDias, double kmTableroInicio) {

      this.cliente = cliente;
      this.vehiculo = vehiculo;
      this.empleado = empleado;
      this.numeroDias = numeroDias;
      this.kmTableroInicio = kmTableroInicio;

      this.montoTotal = calcularMontoTotal();

      cliente.acumularPuntos(montoTotal);
      empleado.calcularComision(montoTotal);
      vehiculo.actualizarKilometraje(kmTableroInicio);
   }

   public Cliente getCliente() {
      return cliente;
   }

   public Vehiculo getVehiculo() {
      return vehiculo;
   }

   public Empleado getEmpleado() {
      return empleado;
   }

   public int getNumeroDias() {
      return numeroDias;
   }

   public void setNumeroDias(int numeroDias) {
      this.numeroDias = numeroDias;
   }

   public double getMontoTotal() {
      return montoTotal;
   }

   public double getKmTableroInicio() {
      return kmTableroInicio;
   }

   
   public double calcularMontoTotal() {
	   
      return numeroDias * vehiculo.getPrecioPorDia();
   }
}
