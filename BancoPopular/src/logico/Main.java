package logico;

public class Main {

	public static void main(String[] args) {

	    // 1. Crear la controladora
	    ClaseControladora control = new ClaseControladora();

	    // 2. Crear clientes
	    Cliente cli1 = new Cliente("001", "Juan", "Perez", "Santo Domingo", "8091112222");
	    Cliente cli2 = new Cliente("002", "Ana", "Gomez", "Santiago", "8293334444");

	    // 3. Agregar clientes al sistema
	    control.agregarCliente(cli1);
	    control.agregarCliente(cli2);

	    // 4. Crear cuentas
	    Cuenta c1 = new Cuenta("C001", Cuenta.CC, 1000, 12, 15);
	    Cuenta c2 = new Cuenta("C002", Cuenta.CV, 2000, 6, 20);

	    // 5. Agregar cuentas al sistema
	    control.agregarCuenta(c1);
	    control.agregarCuenta(c2);

	    // 6. Asignar cuentas a clientes
	    control.asignarCuentaACliente("001", "C001");
	    control.asignarCuentaACliente("002", "C002");

	    // 7. Operaciones bancarias
	    cli1.ingresar("C001", 500);
	    cli2.retirar("C002", 300);

	    // 8. Revisión mensual
	    System.out.println("Saldo total cliente 1: " + cli1.revisionMensual());
	    System.out.println("Saldo total cliente 2: " + cli2.revisionMensual());

	    // 9. Ver puntos
	    System.out.println("Puntos cliente 1: " + cli1.getTotalPuntos());
	    System.out.println("Puntos cliente 2: " + cli2.getTotalPuntos());
	}

}
