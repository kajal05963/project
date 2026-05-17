package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Placement;
import com.example.demo.service.PlacementService;

@RestController
@RequestMapping("/placement")
public class PlacementController {

    @Autowired
    public PlacementService pservice;

    
    @PostMapping("/add")
    public Placement addPlacement(@RequestBody Placement p) {

        return pservice.addPlacement(p);
    }

    
    @GetMapping("/all")
    public List<Placement> getAllPlacements() {

        return pservice.getAllPlacements();
    }

    
    @GetMapping("/{id}")
    public Placement getPlacementById(@PathVariable long id) {

        return pservice.getPlacementById(id);
    }

    
    @PutMapping("/update/{id}")
    public Placement updatePlacement(@PathVariable long id,
                                     @RequestBody Placement p) {

        return pservice.updatePlacement(id, p);
    }
    
    @DeleteMapping("/delete/{id}")
    public String deletePlacement(@PathVariable long id) {

        pservice.deletePlacement(id);

        return "Placement Deleted Successfully";
    }
}