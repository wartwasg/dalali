package com.fintech.dalali.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "landlord")
public class LandLord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    private User user;
    private String businessName;
    private boolean verified;

    @OneToMany(mappedBy = "landLord",cascade = CascadeType.ALL)
    @Column(name = "room_owned")
    private List<Rooms> rooms;


}
