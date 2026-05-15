package com.amitpathak.bookmyshowmay26.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity
public class Booking extends BaseModel {
    @ManyToOne
    private User user;
    private Date bookedAt;
    @ManyToMany
    private List<ShowSeat> seats;
    @Enumerated(EnumType.STRING)
    private BookingStatus status;
    private double amount;
    @OneToMany
    private List<Payment> payments;

}
