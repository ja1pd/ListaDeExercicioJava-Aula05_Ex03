// Nome: João Pedro Bastos Neves
// Matrícula: 1261948367
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner entrada = new Scanner(System.in);

        int op;
        double num1;
        double num2;
        double resultado;


        System.out.print("Digite o primeiro número: ");
        num1 = entrada.nextDouble();

        System.out.print("Digite o segundo número: ");
        num2 = entrada.nextDouble();

        System.out.println("Operações: 1-Soma  2-Subtração  3-Multiplicação  4-Divisão");
        System.out.print("Digite o digito da operação: ");
        op = entrada.nextInt();

        
        switch (op) {
            case 1:

                resultado = num1 + num2;
                System.out.printf("Resultado: " + resultado);

            break;

            case 2:

                resultado = num1 - num2;
                System.out.printf("Resultado: " + resultado);

            break;
                
            case 3:
                resultado = num1 * num2;
                System.out.printf("Resultado: " + resultado);
            break;

            case 4:
                if (num2 != 0) {
                    resultado = num1 / num2;
                    System.out.printf("Resultado: %.2f%n", resultado);
                } else{
                    System.out.print("O divisor não pode ser 0");
                }

            break;
                
            default:
                System.out.print("Escolha uma operação!");
            break;
        }
        entrada.close();
    }
}
