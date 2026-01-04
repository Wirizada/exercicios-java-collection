package br.com.dio.formater;

import java.util.*;
import java.io.*;

public class Formatador {

    public String formatarJSON(List<Campo> campos) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");

        for (int i = 0; i < campos.size(); i++) {
            Campo campo = campos.get(i);
            json.append("  \"").append(campo.getNome()).append("\": ");

            Object valor = campo.getValor();
            if (valor instanceof String) {
                json.append("\"").append(valor).append("\"");
            } else if (valor instanceof List) {
                json.append("[");
                List<?> lista = (List<?>) valor;
                for (int j = 0; j < lista.size(); j++) {
                    json.append("\"").append(lista.get(j)).append("\"");
                    if (j < lista.size() - 1) json.append(", ");
                }
                json.append("]");
            } else {
                json.append(valor);
            }

            if (i < campos.size() - 1) json.append(",");
            json.append("\n");
        }

        json.append("}");
        return json.toString();
    }

    public String formatarXML(List<Campo> campos) {
        StringBuilder xml = new StringBuilder();
        xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        xml.append("<dados>\n");

        for (Campo campo : campos) {
            xml.append("  <").append(campo.getNome()).append(">");
            xml.append(campo.getValor());
            xml.append("</").append(campo.getNome()).append(">\n");
        }

        xml.append("</dados>");
        return xml.toString();
    }

    public String formatarYAML(List<Campo> campos) {
        StringBuilder yaml = new StringBuilder();

        for (Campo campo : campos) {
            yaml.append(campo.getNome()).append(": ");
            Object valor = campo.getValor();

            if (valor instanceof String) {
                yaml.append("\"").append(valor).append("\"");
            } else if (valor instanceof List) {
                List<?> lista = (List<?>) valor;
                yaml.append("[");
                for (int i = 0; i < lista.size(); i++) {
                    yaml.append(lista.get(i));
                    if (i < lista.size() - 1) yaml.append(", ");
                }
                yaml.append("]");
            } else {
                yaml.append(valor);
            }
            yaml.append("\n");
        }

        return yaml.toString();
    }

    public String formatarProperties(List<Campo> campos) {
        Properties props = new Properties();

        for (Campo campo : campos) {
            props.setProperty(campo.getNome(), campo.getValor().toString());
        }

        StringWriter writer = new StringWriter();
        try {
            props.store(writer, "Dados formatados");
        } catch (IOException e) {
            return "Erro ao formatar Properties";
        }

        return writer.toString();
    }

    public String formatarCSV(List<Campo> campos) {
        StringBuilder csv = new StringBuilder();

        for (int i = 0; i < campos.size(); i++) {
            csv.append(campos.get(i).getNome());
            if (i < campos.size() - 1) csv.append(",");
        }
        csv.append("\n");

        for (int i = 0; i < campos.size(); i++) {
            String valor = campos.get(i).getValor().toString();
            if (valor.contains(",")) {
                csv.append("\"").append(valor).append("\"");
            } else {
                csv.append(valor);
            }
            if (i < campos.size() - 1) csv.append(",");
        }

        return csv.toString();
    }

    public String formatarHTML(List<Campo> campos) {
        StringBuilder html = new StringBuilder();
        html.append("<table border=\"1\">\n");
        html.append("  <thead>\n    <tr>\n");

        for (Campo campo : campos) {
            html.append("      <th>").append(campo.getNome()).append("</th>\n");
        }
        html.append("    </tr>\n  </thead>\n  <tbody>\n    <tr>\n");

        for (Campo campo : campos) {
            html.append("      <td>").append(campo.getValor()).append("</td>\n");
        }
        html.append("    </tr>\n  </tbody>\n</table>");

        return html.toString();
    }
}