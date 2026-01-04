import br.com.dio.calc.Operation;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        var scanner = new Scanner(System.in);

        System.out.print("Informe o número da operação que deseja realizar (1 = sum, 2 = subtraction)");
        var input = scanner.nextInt();

        while (input > 2 || input < 1) {;
            System.out.print("Número inválido! Informe o número da operação que deseja realizar (1 = sum, 2 = subtraction)");
            input = scanner.nextInt();
        }

        var selectedOperation = Operation.values()[input - 1];
        System.out.println("informe os números que deseja operar, separados por vírgula: (ex: 1,2,3,4)");
        var numbersInput = scanner.next();

        var numbers = Arrays.stream(numbersInput.split(","))
                .mapToDouble(Double::parseDouble)
                .toArray();

        var result = selectedOperation.getOperationCallback().calculate(numbers);
        System.out.println("O resultado da operação de " + selectedOperation.name() + " é: " + result);
    }
}
