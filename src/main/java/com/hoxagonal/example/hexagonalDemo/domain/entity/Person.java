package com.hoxagonal.example.hexagonalDemo.domain.entity;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Person {

    private Long id;
    private String name;
    private String email;

}