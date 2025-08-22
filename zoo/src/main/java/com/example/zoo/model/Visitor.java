package com.example.zoo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
public class Visitor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long visitorId;

    @Embedded
    private Person person;

    private Integer ticketPrice;
    private LocalDate dateOfVisit;

    public Long getId() {
        return visitorId;
    }
}
