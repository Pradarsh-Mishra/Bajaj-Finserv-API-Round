package com.bajaj.bfhl.dto;

import java.util.List;

public class BFHLRequestDTO {
    private List<String> data;

    public BFHLRequestDTO() {
    }

    public BFHLRequestDTO(List<String> data) {
        this.data = data;
    }

    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }
}
