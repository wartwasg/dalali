package com.fintech.dalali.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class location {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String region;
    private String district;
    private String ward;
    private String street;

    @OneToOne(mappedBy = "location_of_room",cascade = CascadeType.ALL)
    private Rooms room;

}
