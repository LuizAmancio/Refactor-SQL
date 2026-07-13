package br.com.caixa.refactor.exception;

public class SqlValidationException extends RuntimeException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 3776367849841700918L;

	public SqlValidationException(String message) {
		super(message);
	}
}
