package com.gym.Management.controller;
import com.gym.Management.dto.TrainerDTO;
import com.gym.Management.service.TrainerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("api")
@RequiredArgsConstructor
public class TrainerController {

    private final TrainerService trainerService;

    @PostMapping("/trainer")
    public ResponseEntity<TrainerDTO> add(@RequestBody TrainerDTO trainerDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(trainerService.add(trainerDTO));
    }

    @GetMapping("/trainer/{id}")
    public ResponseEntity<TrainerDTO> getById(@PathVariable UUID id){
        return ResponseEntity.ok(trainerService.getById(id));
    }
    @PutMapping("/trainer/{id}")
    public ResponseEntity<TrainerDTO> updateById(@PathVariable UUID id ,@RequestBody TrainerDTO trainerDTO){
        return ResponseEntity.ok(trainerService.updateById(id,trainerDTO));
    }

    @DeleteMapping("/trainer/{id}")
    public ResponseEntity<TrainerDTO> deleteById(@PathVariable UUID id){
        trainerService.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    @GetMapping("/trainer")
    public ResponseEntity<List<TrainerDTO>> getAll(){
        return ResponseEntity.ok(trainerService.getAll());
    }
}
