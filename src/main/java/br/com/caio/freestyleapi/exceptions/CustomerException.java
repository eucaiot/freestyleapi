package br.com.caio.freestyleapi.exceptions;

public class CustomerException extends Exception {

    private final int code;

    public CustomerException(String message, int code) {
        super(message);
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
