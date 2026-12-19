package com;

public interface Reembolsable {
	boolean reembolsar(double monto);

	default void mostrarPoliticaReembolso() {
		System.out.println("Política de reembolso: Ventana estándar de 30 días calendario");
	}

}
