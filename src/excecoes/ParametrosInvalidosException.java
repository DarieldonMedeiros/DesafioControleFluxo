package excecoes;

/**
 * Exceção lançada quando os parâmetros de entrada são inválidos para a operação de contagem.
 * <p>
 * Situação típica: quando o primeiro parâmetro é maior que o segundo,
 * impossibilitando a contagem crescente.
 */
public class ParametrosInvalidosException extends Exception{

    /** Mensagem padrão utilizada quando nenhuma outra mensagem é informada. */
    private static final String DEFAULT_MESSAGE = "Parâmetros inválidos: o segundo parâmetro deve ser maior que o primeiro.";

    /**
     * Cria uma nova exceção com a mensagem padrão.
     */
    public ParametrosInvalidosException() {
        super(DEFAULT_MESSAGE);
    }

    /**
     * Cria uma nova exceção com uma mensagem personalizada.
     *
     * @param message mensagem descritiva do erro
     */
    public ParametrosInvalidosException(String message) {
        super(message);
    }

    /**
     * Cria uma nova exceção com mensagem personalizada e causa raiz.
     *
     * @param message mensagem descritiva do erro
     * @param cause causa original da falha
     */
    public ParametrosInvalidosException(String message, Throwable cause) {
        super(message, cause);
    }
}
