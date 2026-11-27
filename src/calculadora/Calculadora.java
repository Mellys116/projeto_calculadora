package calculadora;

/**
 * Classe responsavel por realizar operacoes matematicas basicas
 * para o modulo financeiro do aplicativo FinancApp.
 *
 * @author Emelly Souza Oliveira
 * @version 2.0
 */
public class Calculadora {

    /** Constante que representa a operacao de adicao. */
    public static final String SOMA = "+";

    /** Constante que representa a operacao de subtracao. */
    public static final String SUBTRACAO = "-";

    /** Constante que representa a operacao de multiplicacao. */
    public static final String MULTIPLICACAO = "*";

    /** Constante que representa a operacao de divisao. */
    public static final String DIVISAO = "/";

    /**
     * Executa o calculo matematico com base nos operandos e no operador informado.
     *
     * @param primeiroNumero Primeiro valor inteiro da operacao.
     * @param segundoNumero  Segundo valor inteiro da operacao.
     * @param operacao       Simbolo da operacao matematica ("+", "-", "*", "/").
     * @return O resultado da operacao em formato decimal ({@code double}).
     * @throws IllegalArgumentException Caso o operador seja nulo, vazio ou nao suportado.
     * @throws ArithmeticException      Caso ocorra tentativa de divisao por zero.
     */
    public double calc(int primeiroNumero, int segundoNumero, String operacao) {
        validarOperador(operacao);

        switch (operacao) {
            case SOMA:
                return somar(primeiroNumero, segundoNumero);
            case SUBTRACAO:
                return subtrair(primeiroNumero, segundoNumero);
            case MULTIPLICACAO:
                return multiplicar(primeiroNumero, segundoNumero);
            case DIVISAO:
                return dividir(primeiroNumero, segundoNumero);
            default:
                throw new IllegalArgumentException("Erro: Operacao invalida (" + operacao + ").");
        }
    }

    /**
     * Verifica se o operador informado nao e nulo ou vazio.
     *
     * @param operacao Simbolo da operacao a ser validada.
     * @throws IllegalArgumentException Se o operador for nulo ou em branco.
     */
    private void validarOperador(String operacao) {
        if (operacao == null || operacao.trim().isEmpty()) {
            throw new IllegalArgumentException("Erro: A operacao nao pode ser nula ou vazia.");
        }
    }

    /**
     * Realiza a soma entre dois numeros inteiros.
     *
     * @param a Primeiro operando.
     * @param b Segundo operando.
     * @return Resultado de {@code a + b}.
     */
    private double somar(int a, int b) {
        return a + b;
    }

    /**
     * Realiza a subtracao entre dois numeros inteiros.
     *
     * @param a Minuendo.
     * @param b Subtraendo.
     * @return Resultado de {@code a - b}.
     */
    private double subtrair(int a, int b) {
        return a - b;
    }

    /**
     * Realiza a multiplicacao entre dois numeros inteiros.
     *
     * @param a Primeiro fator.
     * @param b Segundo fator.
     * @return Resultado de {@code a * b}.
     */
    private double multiplicar(int a, int b) {
        return a * b;
    }

    /**
     * Realiza a divisao entre dois numeros inteiros, validando divisor zero.
     *
     * @param dividendo Numero a ser dividido.
     * @param divisor   Numero pelo qual sera dividido.
     * @return Resultado decimal de {@code dividendo / divisor}.
     * @throws ArithmeticException Caso o {@code divisor} seja igual a zero.
     */
    private double dividir(int dividendo, int divisor) {
        if (divisor == 0) {
            throw new ArithmeticException("Erro: Divisao por zero nao permitida.");
        }
        return (double) dividendo / divisor;
    }
}