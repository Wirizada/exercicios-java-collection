package br.com.dio.phoneformater;

public class ProcessadorTelefone{

    public void processar (Telefone telefone){

        String entrada = telefone.getNumeroOriginal();

        String apenasNumeros = entrada.replaceAll("[^0-9]", "");

        String somentNumeros = entrada.replaceAll("[\\s()\\-0-9]", "");

        if(!somentNumeros.isEmpty()){
            System.out.println("Caracteres inválidos encontrados: " + somentNumeros);
        }

        if(apenasNumeros.isEmpty()){
            telefone.setValido(false);
            return;
        }

        int quantidadeDigitos = apenasNumeros.length();
        String formatado = "";
        String tipo = "";

        switch (quantidadeDigitos) {

            case 8:
                formatado = apenasNumeros.substring(0, 4) + "-" + apenasNumeros.substring(4);
                tipo = "Fixo sem DDD";
                break;

            case 9:
                formatado = apenasNumeros.substring(0, 5) + "-" + apenasNumeros.substring(5);
                tipo = "Celular sem DDD";
                break;

            case 10:
                formatado = "(" + apenasNumeros.substring(0, 2) + ") " +
                        apenasNumeros.substring(2, 6) + "-" + apenasNumeros.substring(6);
                tipo = "Fixo com DDD";
                break;

            case 11:
                formatado = "(" + apenasNumeros.substring(0, 2) + ") " +
                        apenasNumeros.substring(2, 7) + "-" + apenasNumeros.substring(7);
                tipo = "Celular com DDD";
                break;
            default:
                telefone.setValido(false);
                return;
        }

        telefone.setNumeroFormatado(formatado);
        telefone.setTipo(tipo);
        telefone.setValido(true);
    }
}
