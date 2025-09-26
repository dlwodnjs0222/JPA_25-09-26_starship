package com.du.jpastarship.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Data
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Table(name = "StarShip")
public class Starship {
    @Id
    @GeneratedValue
    private long id;
    private String name;
    private double length;
    private double height;
    private String type;
    private String maker;
    private String oner;

}
