package com.hoxagonal.example.hexagonalDemo.adapters.in.web.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PersonResponseDTO {

    private Long id;

    private String name;

    private String email;
}