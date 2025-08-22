package model.exceptions;

// Exceção personalizada para erros de regra de negócio.
// Herda de RuntimeException para não obrigar o tratamento (unchecked exception).
public class BusinessException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public BusinessException(String msg) {
		super(msg); // Passa a mensagem de erro para a superclasse.
	}
}