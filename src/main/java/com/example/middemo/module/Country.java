package com.example.middemo.module;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_country")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Country {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String code;

}
