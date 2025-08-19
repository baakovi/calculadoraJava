// Pacote de leitura e entrada do usuário
import java.util.Scanner;
// Importando mensagem de erro para o catch
import java.util.InputMismatchException;

/**
 * A classe Main interage com o usuário, permitindo que ele escolha
 * a operação matemática que deseja realizar
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // A partir daqui, a variável 'minhaCalculadora' é um objeto que pode
        // acessar todos os métodos públicos da classe Calculadora.
        Calculadora minhaCalculadora = new Calculadora();
        int opcao = 0;

        System.out.println("--- Calculadora Interativa em Java (POO) ---");

        try {
            // Loop para manter o programa em execução até que o usuário decida sair (opcional)
            // Para este exemplo, executaremos uma vez.

            // 1. Apresenta o menu de opções
            System.out.println("\nPor favor, escolha a operação desejada:");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.print("Digite o número da sua opção: ");

            opcao = scanner.nextInt();

            // 2. Solicita os números ao usuário
            System.out.print("\nDigite o primeiro número: ");
            double numero1 = scanner.nextDouble();

            System.out.print("Digite o segundo número: ");
            double numero2 = scanner.nextDouble();

            double resultado = 0;
            String operacaoSimbolo = "";

            // 3. Estrutura de decisão (switch) para chamar o método correto
            switch (opcao) {
                case 1:
                    resultado = minhaCalculadora.somar(numero1, numero2);
                    operacaoSimbolo = "+";
                    break;
                case 2:
                    resultado = minhaCalculadora.subtrair(numero1, numero2);
                    operacaoSimbolo = "-";
                    break;
                case 3:
                    resultado = minhaCalculadora.multiplicar(numero1, numero2);
                    operacaoSimbolo = "*";
                    break;
                case 4:
                    // A divisão é tratada separadamente por causa do possível erro
                    try {
                        resultado = minhaCalculadora.dividir(numero1, numero2);
                        operacaoSimbolo = "/";
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                        // Encerra a execução aqui, pois a operação falhou
                        return;
                    }
                    break;
                default:
                    // Caso o usuário digite uma opção inválida
                    System.out.println("\nOpção inválida! O programa será encerrado.");
                    return; // Encerra o programa
            }

            // 4. Exibe o resultado final
            System.out.printf("\nResultado: %.2f %s %.2f = %.2f\n", numero1, operacaoSimbolo, numero2, resultado);

        } catch (InputMismatchException e) {
            System.out.println("\nErro: Entrada inválida. Por favor, digite apenas números.");
            e.printStackTrace();
        } finally {
            // 5. Fecha o Scanner para liberar recursos, independentemente do que acontecer
            scanner.close();
        }
    }
}