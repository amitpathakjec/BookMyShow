package com.amitpathak.bookmyshowmay26.models;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

import java.awt.print.Book;
import java.util.List;

@Getter
@Setter
@Entity
public class Movie extends BaseModel{
    private String title;
    private String genre;
    private String director;
    private String year;
    private String rating;
    private String duration;

    @Enumerated(EnumType.STRING)
    @ElementCollection
    private List<Feature> features;
}
