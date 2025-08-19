/**
 * A classe Calculadora encapsula as operações matemáticas básicas.
 * Este é um exemplo para estudos de Programação Orientada a Objetos.
 * Os métodos desta classe não são estáticos para que seja necessário
 * criar um objeto (instância) para utilizá-los.
 */
public class Calculadora {

    /**
     * Método para somar dois números do tipo double.
     * @param a O primeiro número.
     * @param b O segundo número.
     * @return A soma de a e b.
     */
    public double somar(double a, double b) {
        return a + b;
    }

    /**
     * Método para subtrair dois números do tipo double.
     * @param a O primeiro número (minuendo).
     * @param b O segundo número (subtraendo).
     * @return A diferença entre a e b.
     */
    public double subtrair(double a, double b) {
        return a - b;
    }

    /**
     * Método para multiplicar dois números do tipo double.
     * @param a O primeiro fator.
     * @param b O segundo fator.
     * @return O produto de a e b.
     */
    public double multiplicar(double a, double b) {
        return a * b;
    }

    /**
     * Método para dividir dois números do tipo double.
     * Inclui uma verificação para evitar a divisão por zero.
     * @param a O dividendo.
     * @param b O divisor.
     * @return O quociente da divisão de a por b.
     * @throws IllegalArgumentException se o divisor (b) for zero.
     */
    public double dividir(double a, double b) {
        if (b == 0) {
            // Lança uma exceção para indicar que a operação é inválida.
            // Boas práticas sugerem lançar exceções em vez de apenas imprimir mensagens.
            throw new IllegalArgumentException("Erro: Divisão por zero não é permitida.");
        }
        return a / b;
    }
}
