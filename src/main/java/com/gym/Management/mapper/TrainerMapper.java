package com.gym.Management.mapper;

import com.gym.Management.dto.TrainerDTO;
import com.gym.Management.entity.TrainerEntity;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TrainerMapper {

    private final ModelMapper modelMapper;

    public TrainerEntity dtoToEntity(TrainerDTO trainerDTO){
        return modelMapper.map(trainerDTO , TrainerEntity.class);
    }

    public TrainerDTO entityToDTO(TrainerEntity trainerEntity){
        return modelMapper.map(trainerEntity , TrainerDTO.class);
    }
}
