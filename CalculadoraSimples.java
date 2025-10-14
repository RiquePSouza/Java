package calculadorasimples;
import java.util.Scanner;
public class CalculadoraSimples {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double num1, num2, resultado = 0;
        char operador;

        System.out.println("=== Calculadora Simples ===");
        System.out.print("Digite o primeiro número: ");
        num1 = input.nextDouble();

        System.out.print("Digite o operador (+, -, *, /): ");
        operador = input.next().charAt(0);

        System.out.print("Digite o segundo número: ");
        num2 = input.nextDouble();

        switch (operador) {
            case '+':
                resultado = num1 + num2;
                break;
            case '-':
                resultado = num1 - num2;
                break;
            case '*':
                resultado = num1 * num2;
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("Erro: divisão por zero não é permitida!");
                    return;
                }
                resultado = num1 / num2;
                break;
            default:
                System.out.println("Operador inválido!");
                return;
        }

        System.out.println("Resultado: " + resultado);
    }
    
}

  
