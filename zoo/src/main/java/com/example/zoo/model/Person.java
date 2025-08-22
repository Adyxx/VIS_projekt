package com.example.zoo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
public class Person {
    private String firstName;
    private String surname;
    private Integer age;
    private String gender;

}
