
package com.akash.fixmyhome.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter

public class HomeService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    public String serviceName;
    private String category;
    private double price;
    private String description;

}
