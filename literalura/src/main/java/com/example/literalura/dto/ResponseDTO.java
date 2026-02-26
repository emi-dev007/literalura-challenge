package com.example.literalura.dto;

import java.util.List;

public class ResponseDTO {
    private Integer count;
    private List<LibroDTO> results;

    public ResponseDTO(){}

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public List<LibroDTO> getResults() {
        return results;
    }

    public void setResults(List<LibroDTO> results) {
        this.results = results;
    }
}
