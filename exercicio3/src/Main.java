import br.com.dio.formater.Campo;
import br.com.dio.formater.Formatador;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Formatador formatador = new Formatador();


        Map<String, Campo> mapaCampos = new LinkedHashMap<>();
        List<Campo> listaCampos = new ArrayList<>();

        System.out.println("=== FORMATADOR PROFISSIONAL DE DADOS ===");
        System.out.print("Quantos campos deseja informar? ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Campo " + (i + 1) + " ---");

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Valor: ");
            String valor = scanner.nextLine();

            System.out.print("Tipo (texto/data/numero_inteiro/numero_decimal/booleano/array): ");
            String tipo = scanner.nextLine();

            Campo campo = new Campo(nome, valor, tipo);

            mapaCampos.put(nome, campo);
            listaCampos.add(campo);
        }

        System.out.println("\n=== CAMPOS CADASTRADOS (via Map) ===");
        for (Map.Entry<String, Campo> entry : mapaCampos.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("\n--- Escolha o formato ---");
        System.out.println("1 - JSON");
        System.out.println("2 - XML");
        System.out.println("3 - YAML");
        System.out.println("4 - Properties (Java nativo)");
        System.out.println("5 - CSV");
        System.out.println("6 - HTML Table");
        System.out.print("Opção: ");
        int opcao = scanner.nextInt();

        System.out.println("\n=== RESULTADO ===");

        switch (opcao) {
            case 1:
                System.out.println(formatador.formatarJSON(listaCampos));
                break;
            case 2:
                System.out.println(formatador.formatarXML(listaCampos));
                break;
            case 3:
                System.out.println(formatador.formatarYAML(listaCampos));
                break;
            case 4:
                System.out.println(formatador.formatarProperties(listaCampos));
                break;
            case 5:
                System.out.println(formatador.formatarCSV(listaCampos));
                break;
            case 6:
                System.out.println(formatador.formatarHTML(listaCampos));
                break;
            default:
                System.out.println("Opção inválida!");
        }

        System.out.println("\n--- Busca rápida por nome de campo ---");
        System.out.print("Digite o nome de um campo para buscar: ");
        scanner.nextLine();
        String nomeBusca = scanner.nextLine();

        if (mapaCampos.containsKey(nomeBusca)) {
            System.out.println("Encontrado: " + mapaCampos.get(nomeBusca));
        } else {
            System.out.println("Campo não encontrado!");
        }

        scanner.close();
    }
}