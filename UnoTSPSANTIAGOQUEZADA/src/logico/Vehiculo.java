package logico;

public class Vehiculo {

   private String matricula;
   private String marca;
   private String modelo;
   private int anio;
   private double precioPorDia;
   private String estado;
   private double kmRecorridos;
   private double kmUltimoMantenimiento;

   private static final double kmMantenimiento = 5000;

   public Vehiculo(String matricula, String marca, String modelo, int anio,
                   double precioPorDia, double kmRecorridos) {

      this.matricula = matricula;
      this.marca = marca;
      this.modelo = modelo;
      this.anio = anio;
      this.precioPorDia = precioPorDia;
      this.kmRecorridos = kmRecorridos;
      this.kmUltimoMantenimiento = kmRecorridos;
      this.estado = "DISPONIBLE";
   }

  
   public String getMatricula() {
      return matricula;
   }

   public String getMarca() {
      return marca;
   }

   public String getModelo() {
      return modelo;
   }

   public int getAnio() {
      return anio;
   }

   public double getPrecioPorDia() {
      return precioPorDia;
   }

   public void setPrecioPorDia(double precioPorDia) {
      this.precioPorDia = precioPorDia;
   }

   public String getEstado() {
      return estado;
   }

   public double getKmRecorridos() {
      return kmRecorridos;
   }

   public double getKmUltimoMantenimiento() {
      return kmUltimoMantenimiento;
   }

   
   
   public boolean estaDisponible() {
	   
      return estado.equals("DISPONIBLE");
   
   }

   public void actualizarKilometraje(double kmTableroActual) {
     
	   if (kmTableroActual > kmRecorridos) {
         kmRecorridos = kmTableroActual;
      }
   }

   
   public boolean necesitaMantenimiento() {
	   
	 
	 
     
	   return (kmRecorridos - kmUltimoMantenimiento) >= kmMantenimiento;
   }

  
   public void enviarMantenimiento() {
     
	   if (estaDisponible() && necesitaMantenimiento()) {
         estado = "MANTENIMIENTO";
         kmUltimoMantenimiento = kmRecorridos;
      }
   }


   public void rentar() {
      if (estaDisponible()) {
         estado = "RENTADO";
      }
   }

   public void regresar() {
      estado = "DISPONIBLE";
   }
}
