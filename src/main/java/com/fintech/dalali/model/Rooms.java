package com.fintech.dalali.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Rooms {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "landlord_id")
    private LandLord landLord;

    @OneToOne
    @JoinColumn(name = "location_id")
    private location location_of_room;

    private String title;

    private String description;

    private boolean is_available;

    @OneToOne(mappedBy = "rooms",cascade = CascadeType.ALL)
    private RoomImage roomImage;

    @ManyToMany(cascade = {CascadeType.DETACH, CascadeType.MERGE, CascadeType.PERSIST, CascadeType.REFRESH})
    private List<Amenity> amenities = new ArrayList<>();

    @OneToOne(cascade = CascadeType.ALL)
    private Booking booking;

}
