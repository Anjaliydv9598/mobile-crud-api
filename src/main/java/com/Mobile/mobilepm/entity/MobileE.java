package com.Mobile.mobilepm.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MobileE {

    @Id
    private String id;
    private String name;
    private String brand;
    private String model;
    private double price;
    private String color;
    private int ram;
    private int storage;
    private int battery;
}
