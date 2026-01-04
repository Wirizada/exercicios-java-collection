package br.com.dio.formater;

public class Campo {
    private String nome;
    private Object valor;
    private TipoDado tipo;

    enum TipoDado {
        TEXTO,
        DATA,
        DATA_HORA,
        NUMERO_INTEIRO,
        NUMERO_DECIMAL,
        BOOLEANO,
        ARRAY;

        public static TipoDado fromString(String tipo) {
            try {
                return TipoDado.valueOf(tipo.toUpperCase().replace(" ", "_"));
            } catch (IllegalArgumentException e) {
                return TEXTO;
            }
        }
    }

    public Campo(String nome, String valorStr, String tipoStr) {
        this.nome = nome;
        this.tipo = TipoDado.fromString(tipoStr);
        this.valor = converterValor(valorStr, this.tipo);
    }

    private Object converterValor(String valorStr, TipoDado tipo) {
        try {
            switch (tipo) {
                case NUMERO_INTEIRO:
                    return Integer.parseInt(valorStr);
                case NUMERO_DECIMAL:
                    return Double.parseDouble(valorStr);
                case BOOLEANO:
                    return Boolean.parseBoolean(valorStr);
                case ARRAY:
                    return java.util.Arrays.asList(valorStr.split(","));
                default:
                    return valorStr;
            }
        } catch (Exception e) {
            return valorStr;
        }
    }

    public String getNome() {
        return nome;
    }

    public Object getValor() {
        return valor;
    }

    public TipoDado getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return String.format("%s: %s (%s)", nome, valor, tipo);
    }
}