 package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Fine;
import com.examly.springapp.service.FineService;

@RestController
@RequestMapping("/api/fines")
public class FineController {

    @Autowired
    private FineService fineService;

    // create fine
    @PostMapping
    public ResponseEntity<?> createFine(@RequestBody Fine fine) {
        Fine saved = fineService.createFine(fine);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // get all fines
    @GetMapping
    public ResponseEntity<?> getAllFines() {
        List<Fine> list = fineService.getAllFines();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    // get fine by id
    @GetMapping("/{id}")
    public ResponseEntity<?> getFineById(@PathVariable Long id) {

        Optional<Fine> fine = fineService.getFineById(id);
        if (!fine.isPresent()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(fine.get(), HttpStatus.OK);
    }

    // update fine
    @PutMapping("/{id}")
    public ResponseEntity<?> updateFine(@PathVariable Long id,
                                        @RequestBody Fine fine) {

        Fine updated = fineService.updateFine(id, fine);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    // delete fine
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteFine(@PathVariable Long id) {

        fineService.deleteFine(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
