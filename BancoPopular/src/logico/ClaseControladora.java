package logico;

import java.util.ArrayList;


public class ClaseControladora{

	private ArrayList<Cliente> clientes = new ArrayList<>();
	private ArrayList<Cuenta> cuentas  = new ArrayList<>();


	public ClaseControladora() {
		clientes = new ArrayList<>();
		cuentas = new ArrayList<>();
	}

	public void agregarCliente (Cliente cliente)
	{
		clientes.add(cliente);

	}
	public void agregarCuenta(Cuenta cuenta ) {
		cuentas.add(cuenta);
	}
	public Cliente buscarCliente(String cedula)
	{
		for (Cliente c : clientes) {

			if(c.getCedula().equals(cedula))
			{
				return c;

			}

		}
		return null; 


	}

	public Cuenta buscarCuenta(String codigo) {
		for (Cuenta c : cuentas) {
			if (c.getCodigo().equals(codigo)) {
				return c;
			}
		}
		return null;
	}

	public void asignarCuentaACliente(String cedula, String codigoCuenta) {
		Cliente cliente = buscarCliente(cedula);
		Cuenta cuenta = buscarCuenta(codigoCuenta);

		if (cliente != null && cuenta != null) {
			cliente.agregarCuenta(cuenta);
		}
	}


}


