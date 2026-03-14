package com.gym.Management.service;

import com.gym.Management.dto.TrainerDTO;
import com.gym.Management.entity.MemberEntity;
import com.gym.Management.entity.TrainerEntity;
import com.gym.Management.mapper.TrainerMapper;
import com.gym.Management.repository.TrainerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TrainerService {

    private final TrainerMapper trainerMapper;
    private final TrainerRepository trainerRepository;

    public TrainerDTO add(TrainerDTO trainerDTO){
        TrainerEntity trainerEntity = trainerMapper.dtoToEntity(trainerDTO);
        if(trainerEntity.getMemberEntity() != null){
            for (MemberEntity member : trainerEntity.getMemberEntity()){
                member.setTrainerEntity(trainerEntity);
            }
        }
        trainerRepository.save(trainerEntity);
        return trainerMapper.entityToDTO(trainerEntity);
    }
    public TrainerDTO getById(UUID id){
        TrainerEntity trainerEntity = trainerRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "id is not found"));
        return trainerMapper.entityToDTO(trainerEntity);
    }
    public TrainerDTO updateById(UUID id , TrainerDTO trainerDTO){
        TrainerEntity trainerEntity = trainerRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "id is not found"));
        trainerEntity.setName(trainerDTO.getName());
        trainerEntity.setSpecialization(trainerDTO.getSpecialization());
        trainerRepository.save(trainerEntity);
        return trainerMapper.entityToDTO(trainerEntity);
    }
    public void deleteById(UUID id){
        TrainerEntity trainerEntity = trainerRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "id is not found"));
    trainerRepository.delete(trainerEntity);
    }
    public List<TrainerDTO> getAll(){
        List<TrainerEntity> trainerEntities = trainerRepository.findAll();
        List<TrainerDTO> dtoList = new ArrayList<>();
        for(TrainerEntity entity : trainerEntities){
            TrainerDTO trainerDTO = trainerMapper.entityToDTO(entity);
            dtoList.add(trainerDTO);
        }
        return dtoList;
    }
}
