import br.com.dio.phoneformater.ProcessadorTelefone;
import br.com.dio.phoneformater.Telefone;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ProcessadorTelefone processador = new ProcessadorTelefone();

        List<Telefone> telefones = new ArrayList<>();

        System.out.println("=======================================");
        System.out.println("  Processador de Números de Telefone");
        System.out.println("=======================================");

        while (true) {
            System.out.print("Digite um número de telefone (ou 'sair' para encerrar): ");
            String entrada = input.nextLine();

            if (entrada.equalsIgnoreCase("sair")) {
                break;
            }

            Telefone telefone = new Telefone(entrada);
            processador.processar(telefone);
            telefones.add(telefone);

            if (telefone.isValido()) {
                System.out.println("Número válido: " + telefone.getNumeroFormatado() + " (" + telefone.getTipo() + ")");
            } else {
                System.out.println("Número inválido.");
            }
        }

        System.out.println("=====================================");
        System.out.println("  Resumo dos Números Processados");
        System.out.println("=====================================");

        int validos = 0;
        int invalidos = 0;

        for (Telefone telefone : telefones) {
            if (telefone.isValido()) {
                validos++;
            } else {
                invalidos++;
            }
        }

        System.out.println(validos + " telefones validos.");
        System.out.println(invalidos + " telefones inválidos.");
        System.out.println("=====================================");

        Map<String, Integer> contagemPorTipo = new HashMap<>();

        for (Telefone telefone : telefones) {
            if (telefone.isValido()) {
                String tipo = telefone.getTipo();
                contagemPorTipo.put(tipo, contagemPorTipo.getOrDefault(tipo, 0) + 1);
            }
        }

        System.out.println("=====================================");
        System.out.println("  Contagem por Tipo de Telefone");
        System.out.println("=====================================");
        for (Map.Entry<String, Integer> entry : contagemPorTipo.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        input.close();
    }
}