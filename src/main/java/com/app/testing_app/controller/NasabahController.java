package com.app.testing_app.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.testing_app.entity.Nasabah;
import com.app.testing_app.service.NasabahService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value = "/nasabah")
@RequiredArgsConstructor
public class NasabahController {

    private final NasabahService nasabahService;
    
    @PostMapping
    public ResponseEntity<Nasabah> create(@RequestBody Nasabah nasabah){
        return ResponseEntity.status(HttpStatus.OK.
            value()).body(nasabahService.save(nasabah));
    }

    @GetMapping
    public ResponseEntity<Map<String,List<Nasabah>>> list(){
        return ResponseEntity.status(HttpStatus.OK.value())
        .body(nasabahService.list());

    }

}
