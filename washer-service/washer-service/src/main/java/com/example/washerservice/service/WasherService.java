package com.example.washerservice.service;


import com.example.washerservice.entity.Washer;
import com.example.washerservice.repository.WasherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WasherService {
    private final WasherRepository washerRepository;

    public WasherService(WasherRepository washerRepository) {
        this.washerRepository = washerRepository;
    }

    public List<Washer> getAllWashers() {
        return washerRepository.findAll();
    }

    public Optional<Washer> getWasherById(Long id) {
        return washerRepository.findById(id);
    }

    public Washer createWasher(Washer washer) {
        return washerRepository.save(washer);
    }

    public void deleteWasher(Long id) {
        washerRepository.deleteById(id);
    }
}
