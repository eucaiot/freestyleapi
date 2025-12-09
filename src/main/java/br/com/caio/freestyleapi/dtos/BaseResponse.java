package br.com.caio.freestyleapi.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BaseResponse<T> {

    private T data;

    @JsonProperty("pagination")
    private PaginationResponse paginationResponse;

    public BaseResponse(T data) {
        this.data = data;
    }

    public BaseResponse(T data, PaginationResponse paginationResponse) {
        this.data = data;
        this.paginationResponse = paginationResponse;
    }

    public T getData() {
        return data;
    }

    public PaginationResponse getPaginationDto() {
        return paginationResponse;
    }
}
