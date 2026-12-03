
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("======== CALCULADORA ========");

        System.out.println("Digite o primeiro número:");
        double number1 = scanner.nextDouble();

        System.out.println("Digite o segundo número:");
        double number2 = scanner.nextDouble();

        System.out.println("ESCOLHA UMA OPÇÃO:");
        System.out.println("1 - Adição");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");

        int opcao = scanner.nextInt();

        double resultado = 0;
        switch (opcao) {

            case 1:
                resultado = number1 + number2;
                break;
            case 2:
                resultado = number1 - number2;
                break;
            case 3:
                resultado = number1 * number2;
                break;
            case 4:
               resultado = number1 / number2;
                break;
            default:
                System.out.println("Opção inválida!");
                break;
        }

        System.out.println("Sua escolha: " + opcao);

        System.out.println("Resultado: " + resultado );

        scanner.close();


    }
}



