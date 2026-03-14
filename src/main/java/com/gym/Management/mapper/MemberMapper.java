package com.gym.Management.mapper;

import com.gym.Management.dto.MemberDTO;
import com.gym.Management.entity.MemberEntity;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MemberMapper {

    private final ModelMapper modelMapper;

    public MemberEntity dtoToEntity(MemberDTO memberDTO){
        return modelMapper.map(memberDTO , MemberEntity.class);
    }

    public MemberDTO entityToDto(MemberEntity memberEntity){
        return modelMapper.map(memberEntity , MemberDTO.class);
    }
}
