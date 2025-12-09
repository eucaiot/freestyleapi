package br.com.caio.freestyleapi.exceptions;

public class CategoryException extends Exception {

    private final int code;

    public CategoryException(String message, int code) {
        super(message);
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
