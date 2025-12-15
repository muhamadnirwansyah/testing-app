package com.app.testing_app.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import com.app.testing_app.entity.Nasabah;
import com.app.testing_app.repository.NasabahRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class NasabahServiceImpl implements NasabahService {

    private final NasabahRepository nasabahRepository;

    @Override
    public Nasabah save(Nasabah nasabah) {
        log.info("process save new nasabah..");
       return nasabahRepository.save(nasabah);
    }

    @Override
    public Map<String,List<Nasabah>> list() {
        log.info("process fetching data nasabah..");
        Map<String,List<Nasabah>> map = new HashMap<>();
        map.put("nasabahList", nasabahRepository.findAll());
        return map;
    }
    
}
