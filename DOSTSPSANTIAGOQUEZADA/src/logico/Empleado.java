package logico;

public abstract class Empleado {

   
   private String identificador;
   private String nombre;

   public Empleado(String identificador, String nombre) {
      this.identificador = identificador;
      this.nombre = nombre;
   }
   
   public String getIdentificador() {
      return identificador;
   }
   public String getNombre() {
      return nombre;
   }
   public void setIdentificador(String identificador) {
      this.identificador = identificador;
   }
   public void setNombre(String nombre) {
      this.nombre = nombre;
   }
   public abstract double calcularPago();
}