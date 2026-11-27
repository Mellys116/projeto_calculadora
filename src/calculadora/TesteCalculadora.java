package calculadora;

/**
 * Classe responsavel por executar os testes unitarios funcionais da classe {@link Calculadora},
 * validando operacoes basicas, divisao por zero e operacoes invalidas.
 *
 * @author Emelly Souza Oliveira
 * @version 2.0
 */
public class TesteCalculadora {

    /**
     * Ponto de entrada para execucao dos cenarios de teste da calculadora.
     *
     * @param args Argumentos de linha de comando (nao utilizados).
     */
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        System.out.println("=== INICIANDO TESTES UNITARIOS - FINANCAPP ===\n");

        executarTesteOperacao(calc, 10, 5, "+", "15.0");
        executarTesteOperacao(calc, 10, 5, "-", "5.0");
        executarTesteOperacao(calc, 10, 5, "*", "50.0");
        executarTesteOperacao(calc, 10, 4, "/", "2.5");
        executarTesteOperacao(calc, 10, 0, "/", "Erro: Divisao por zero nao permitida.");
        executarTesteOperacao(calc, 10, 5, "%", "Erro: Operacao invalida (%).");

        System.out.println("\n=== FIM DA EXECUCAO DOS TESTES ===");
    }

    /**
     * Executa um caso de teste individual e exibe no console as entradas,
     * o resultado esperado e o resultado obtido sem interromper o programa.
     *
     * @param calc     Instancia da classe {@link Calculadora}.
     * @param a        Primeiro numero de entrada.
     * @param b        Segundo numero de entrada.
     * @param op       Operador matematico testado.
     * @param esperado Descricao ou valor do resultado esperado.
     */
    private static void executarTesteOperacao(Calculadora calc, int a, int b, String op, String esperado) {
        System.out.println("Entrada: a = " + a + ", b = " + b + ", op = '" + op + "'");
        System.out.println("Resultado Esperado: " + esperado);

        try {
            double obtido = calc.calc(a, b, op);
            System.out.println("Resultado Obtido:   " + obtido);
        } catch (ArithmeticException | IllegalArgumentException e) {
            System.out.println("Resultado Obtido:   " + e.getMessage());
        }
        System.out.println("--------------------------------------------------");
    }
}