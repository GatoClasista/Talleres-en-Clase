package com;

public class Main {
	public static void main(String[] args) {
		MetodoPago[] metodos = new MetodoPago[2];
		metodos[0] = new TarjetaCredito("Mauro Viracocha", 200.0, 300.0);
		metodos[1] = new TransferenciaBancaria("Saul Chillagana", 150.0);

		System.out.println("\n<<<< Cobros en USD >>>>");
		for (int i = 0; i < metodos.length; i++) {
			metodos[i].procesarPago(100.0);
		}

		System.out.println("\n<<<< Cobro multimoneda (EUR) >>>>");
		metodos[0].procesarPago(50.0, "EUR");

		System.out.println("\n<<<< Inspección de reembolsos >>>>");
		for (int i = 0; i < metodos.length; i++) {
			if (metodos[i] instanceof Reembolsable) {
				Reembolsable reembolsable = (Reembolsable) metodos[i];
				reembolsable.mostrarPoliticaReembolso();
				reembolsable.reembolsar(40.0);
			} else {
				System.out.println("[INFO] " + metodos[i].getTitular() + " no admite reembolsos");
			}
		}
	}
}
