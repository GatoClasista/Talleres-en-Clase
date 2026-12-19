package com;

public abstract class MetodoPago {
	protected String titular;
	protected double saldoDisponible;
	protected String idAuditoria;
	public static int totalMetodosCreados;

	static {
		totalMetodosCreados = 0;
		System.out.println("[AUDITORIA SISTEMA] Módulo de Métodos de Pago inicializado formalmente");
	}

	{
		totalMetodosCreados++;
		this.idAuditoria = "AUD-0000000" + totalMetodosCreados;
		System.out.println("[AUDITORIA INSTANCIA] Correlativo " + totalMetodosCreados + " | ID: " + this.idAuditoria);
	}

	public MetodoPago(String titular, double saldo) {
		this.titular = titular;
		this.saldoDisponible = saldo;
	}

	public abstract boolean procesarPago(double monto);

	public boolean procesarPago(double monto, String moneda) {
		double tasa = 1.0;
		String monedaNormalizada = "USD";

		if (moneda != null) {
			monedaNormalizada = moneda.toUpperCase();
		}

		if (monedaNormalizada.equals("EUR")) {
			tasa = 1.10;
		} else if (monedaNormalizada.equals("MXN")) {
			tasa = 0.055;
		}
		double montoConvertido = monto * tasa;
		System.out.println("[MULTIMONEDA] " + titular + " (" + idAuditoria + ") | " + monto + " " + monedaNormalizada
				+ " * tasa " + tasa + ": " + montoConvertido + " USD");
		return procesarPago(montoConvertido);
	}

	public String getTitular() {
		return titular;
	}

	public double getSaldoDisponible() {
		return saldoDisponible;
	}
}
