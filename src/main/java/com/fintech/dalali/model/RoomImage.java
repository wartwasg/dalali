package com.fintech.dalali.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class RoomImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String url;
    @OneToOne
    @JoinColumn(name = "room_id")
    private Rooms rooms;
}
