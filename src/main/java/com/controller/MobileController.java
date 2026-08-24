package com.controller;

import com.entity.MobileEntity;
import com.service.MobileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mobile")
public class MobileController {

    private final MobileService service;

    public MobileController(MobileService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<MobileEntity> create(
            @RequestBody MobileEntity mobile) {

        return ResponseEntity.ok(
                service.save(mobile));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MobileEntity> update(
            @PathVariable Long id,
            @RequestBody MobileEntity mobile) {

        return ResponseEntity.ok(
                service.update(id, mobile));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MobileEntity> get(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.getById(id));
    }

    @DeleteMapping("/{id}")
    public String delete(
            @PathVariable Long id) {

        service.delete(id);

        return "Deleted :" + id;
    }
}
