package com.amitpathak.bookmyshowmay26.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Entity
public class ShowSeat extends BaseModel{
    @OneToOne
    private Seat seat;
    @ManyToOne
    private Show show;

    @Enumerated(EnumType.STRING)
    private ShowSeatStatus showSeatStatus;

    private Date bookedAt;
}
