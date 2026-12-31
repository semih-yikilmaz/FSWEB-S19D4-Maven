package com.workintech.s19d1.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "movies")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String directorName;

    private Integer rating;

    private LocalDate releaseDate;

    @ManyToMany(mappedBy = "movies")
    private List<Actor> actors = new ArrayList<>();

    public void addActor(Actor actor) {
        if (actor != null) {
            if (this.actors == null) {
                this.actors = new ArrayList<>();
            }

            if (!this.actors.contains(actor)) {
                this.actors.add(actor);
            }

            if (actor.getMovies() == null) {
                actor.setMovies(new ArrayList<>());
            }

            if (!actor.getMovies().contains(this)) {
                actor.getMovies().add(this);
            }
        }
    }
}