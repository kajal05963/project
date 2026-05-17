package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Placement;
import com.example.demo.repository.PlacementRepository;

@Service
public class PlacementService {

    @Autowired
    public PlacementRepository prepo;

    
    public Placement addPlacement(Placement p) {

        return prepo.save(p);
    }

    
    public List<Placement> getAllPlacements() {

        return prepo.findAll();
    }

    
    public Placement getPlacementById(long id) {

        return prepo.findById(id).orElse(null);
    }

    
    public Placement updatePlacement(long id, Placement p) {

        Placement pl = prepo.findById(id).orElse(null);

        if(pl != null) {

            pl.setName(p.getName());
            pl.setCollege(p.getCollege());
            pl.setDate(p.getDate());
            pl.setQualification(p.getQualification());
            pl.setYear(p.getYear());

            return prepo.save(pl);
        }

        return null;
    }
    
    public void deletePlacement(long id) {

        prepo.deleteById(id);
    }
}