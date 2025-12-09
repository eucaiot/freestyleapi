package br.com.caio.freestyleapi.exceptions;

public class UserException extends Exception {

    private final int code;

    public UserException(String message, int code) {
        super(message);
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
