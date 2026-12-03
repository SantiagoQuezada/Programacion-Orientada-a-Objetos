package logico;

public class Cuenta {

	private String codigo;
	private int mesesApertura;
	private String tipo; 
	private double saldo;
	private int diaCorte; 
	private String estado; 
	private int puntos;

	public static final String CC ="CC";
	public static final String CV ="CV";
	public static final String FI ="FI";

	public static final String HABILITADA= "HABILITADA";
	public static final String CANCELADA= "CANCELADA";
	public static final String BLOQUEADA = "BLOQUEADA";

	public Cuenta(String codigo, String tipo, double saldoInicial,
			int mesesApertura, int diaCorte) {

		this.codigo = codigo;
		this.tipo = tipo;
		this.saldo = saldoInicial;
		this.mesesApertura = mesesApertura;
		this.diaCorte = diaCorte;
		this.estado = HABILITADA;
		this.puntos = 0;
	}


	public Cuenta(String codigo, int mesesApertura, int diaCorte) {
		super();
		this.codigo = codigo;
		this.mesesApertura = mesesApertura;
		this.diaCorte = diaCorte;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public int getMesesApertura() {
		return mesesApertura;
	}

	public void setMesesApertura(int mesesApertura) {
		this.mesesApertura = mesesApertura;
	}

	public int getDiaCorte() {
		return diaCorte;
	}

	public void setDiaCorte(int diaCorte) {
		this.diaCorte = diaCorte;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	public int getPuntos() {
		return puntos;
	}

	public void setPuntos(int puntos) {
		this.puntos = puntos;
	}

	public void ingresar (double monto)
	{

		if (monto>0 && estado.equals(HABILITADA))
		{

			saldo+=monto;
			puntos += (int)(monto/6);
		}
	} 

	public boolean retirar(double monto) {

		if (!estado.equals(HABILITADA) || monto <= 0)
		{
			return false;

		}

		if (tipo.equals(CV))
		{
			return false;
		}

		if (tipo.equals(CC))
		{
			if(monto <=saldo)
			{
				saldo-=monto;

				return true;

			}
			return false;
		}	
		if (tipo.equals(FI)) {

			if(monto <=saldo +500)
			{
				saldo-=monto;
				if (saldo<0)
				{
					estado = BLOQUEADA;	
				}
				return true;


			}
			return false;
		}
		return false;
	}


	public void revisionMensual() {


		double interes = 0;
		if (tipo.equals(CC)) {
			interes =0.01;	
		}else if (tipo.equals(CV)){
			interes =0.02;
		}else if(tipo.equals(FI)) {
			interes =0.04;
		}
		saldo = saldo + (saldo * interes) - (mesesApertura * 3);
	}

}
