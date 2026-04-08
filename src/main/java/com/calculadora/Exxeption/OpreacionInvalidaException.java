package com.calculadora.Exxeption;

public class OpreacionInvalidaException extends RuntimeException{

	private static final long serialVersionUID = 6561932678452142695L;

	public OpreacionInvalidaException(String mensaje) {
		super(mensaje);
	}
}
