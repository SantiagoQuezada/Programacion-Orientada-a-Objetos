package logico;
import java.util.ArrayList;


public class Cliente {

    private String cedula;
    private String nombre;
    private String apellidos;
    private String direccion;
    private String telefono;
    private ArrayList <Cuenta> cuentas = new ArrayList<>();
    

    public Cliente(String cedula, String nombre, String apellidos,
                   String direccion, String telefono) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.direccion = direccion;
        this.telefono = telefono;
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

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    
    public void agregarCuenta(Cuenta cuenta){
    	
    	cuentas.add(cuenta);
    }
    private Cuenta buscarCuenta(String codigo) {
    	
    	for (Cuenta c : cuentas)
    	{
    		if (c.getCodigo().equals(codigo)) {
    			
    			return c;
    		}
    		
    	}
    	return null;
    }
    
    public void ingresar (String codigoCuenta, double monto) {
    	
    	Cuenta c = buscarCuenta(codigoCuenta);
    	if ( c != null) {
    		c.ingresar(monto);
    	}    	
    }
    
    public boolean retirar(String codigoCuenta, double monto) {
    	
    	Cuenta c = buscarCuenta(codigoCuenta);
    	if(c != null)
    	{
    		return c.retirar(monto);
    	}
    		
    	return false;
    
    	
    }
    
    
    public double revisionMensual() {
    	
    	double total =0;
    	
    	for (Cuenta c : cuentas) {
    		c.revisionMensual();
    		total+=c.getSaldo();		
    	}
      	
    	return total;
      	
    }
    public int getTotalPuntos() {
    	int total =0;
    	
    	for (Cuenta c : cuentas )
    	{
    		
    		total += c.getPuntos();
    		
    	}
    	
    	return total;
    }

}
