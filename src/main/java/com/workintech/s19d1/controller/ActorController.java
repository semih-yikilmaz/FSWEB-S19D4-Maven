package com.workintech.s19d1.controller;

import com.workintech.s19d1.dto.ActorRequest;
import com.workintech.s19d1.entity.Actor;
import com.workintech.s19d1.entity.Movie;
import com.workintech.s19d1.service.ActorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import com.workintech.s19d1.util.HollywoodValidation;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Slf4j
public class ActorController {

    private final ActorService actorService;

    @GetMapping({"/actor", "/actors"})
    public List<Actor> findAll() {
        return actorService.findAll();
    }

    @GetMapping({"/actor/{id}", "/actors/{id}"})
    public Actor findById(@PathVariable Long id) {
        return actorService.findById(id);
    }

    @PostMapping({"/actor", "/actors"})
    public Actor save(@RequestBody ActorRequest actorRequest) {

        Actor actor = actorRequest.getActor();

        if (actorRequest.getMovies() != null) {
            for (Movie movie : actorRequest.getMovies()) {
                actor.addMovie(movie);
            }
        }

        HollywoodValidation.validateActor(actor);
        return actorService.save(actor);
    }

    @PutMapping({"/actor/{id}", "/actors/{id}"})
    public Actor update(
            @PathVariable Long id,
            @RequestBody Actor newActor
    ) {

        Actor existingActor = actorService.findById(id);

        existingActor.setFirstName(newActor.getFirstName());
        existingActor.setLastName(newActor.getLastName());
        existingActor.setGender(newActor.getGender());
        existingActor.setBirthDate(newActor.getBirthDate());

        HollywoodValidation.validateActor(existingActor);
        return actorService.save(existingActor);
    }

    @DeleteMapping({"/actor/{id}", "/actors/{id}"})
    public Actor delete(@PathVariable Long id) {

        Actor actor = actorService.findById(id);

        actorService.delete(actor);

        return actor;
    }
}