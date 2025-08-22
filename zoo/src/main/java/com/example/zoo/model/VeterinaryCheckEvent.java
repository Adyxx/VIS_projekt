package com.example.zoo.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@DiscriminatorValue("VET_CHECK")
public class VeterinaryCheckEvent extends Event {
    private String checkType;
}
