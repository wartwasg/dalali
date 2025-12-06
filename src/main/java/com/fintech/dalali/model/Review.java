package com.fintech.dalali.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Entity
@Data
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private List<User> users;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Rooms rooms;

    private String rating;

    private String comment;

    private Date date = new Date();

}
