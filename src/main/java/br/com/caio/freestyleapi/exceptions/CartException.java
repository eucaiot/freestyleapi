package br.com.caio.freestyleapi.exceptions;

public class CartException extends Exception {

    private final int code;

    public CartException(String message, int code) {
        super(message);
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
