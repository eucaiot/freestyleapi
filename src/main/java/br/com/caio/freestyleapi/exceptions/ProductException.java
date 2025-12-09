package br.com.caio.freestyleapi.exceptions;

public class ProductException extends Exception {

    private final int code;

    public ProductException(String message, int code) {
        super(message);
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
