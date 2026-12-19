package com;

public class TransferenciaBancaria extends MetodoPago {
	private static final double COMISION_FIJA = 1.50;

	public TransferenciaBancaria(String titular, double saldo) {
		super(titular, saldo);
	}

	@Override
	public boolean procesarPago(double monto) {
		if (monto <= 0) {
			System.out.println("[RECHAZADO] Monto inválido en transferencia de " + titular);
			return false;
		}

		double costoTotal = monto + COMISION_FIJA;
		if (saldoDisponible < costoTotal) {
			System.out.println("[RECHAZADO] Fondos insuficientes en transferencia de " + titular
					+ " (Requerido con comisión: " + costoTotal + " USD, Saldo: " + saldoDisponible + " USD)");
			return false;
		}

		saldoDisponible = saldoDisponible - costoTotal;
		System.out.println("[APROBADO] Transferencia (" + idAuditoria + ") | " + titular + " | Monto: " + monto
				+ " USD | Comisión: " + COMISION_FIJA + " USD" + " | Saldo restante: " + saldoDisponible + " USD");
		return true;
	}
}