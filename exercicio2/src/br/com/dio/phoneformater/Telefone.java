package br.com.dio.phoneformater;

public class Telefone {

    private String numeroOriginal;
    private String numeroFormatado;
    private String tipo;
    private boolean valido;

    public Telefone(String numeroOriginal){
        this.numeroOriginal = numeroOriginal;
        this.valido = false;
    }

    public String getNumeroOriginal() {
        return numeroOriginal;
    }

    public void setNumeroOriginal(String numeroOriginal) {
        this.numeroOriginal = numeroOriginal;
    }

    public String getNumeroFormatado() {
        return numeroFormatado;
    }

    public void setNumeroFormatado(String numeroFormatado) {
        this.numeroFormatado = numeroFormatado;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public boolean isValido() {
        return valido;
    }

    public void setValido(boolean valido) {
        this.valido = valido;
    }

    @Override
    public String toString() {
        if (valido) {
            return numeroOriginal + " - " + numeroFormatado + " (" + tipo + ")";
        }
        return numeroOriginal + " - inválido";
    }
}
