package com.gym.Management.service;


import com.gym.Management.dto.MemberDTO;
import com.gym.Management.entity.MemberEntity;
import com.gym.Management.mapper.MemberMapper;
import com.gym.Management.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberMapper memberMapper;
    private final MemberRepository memberRepository;

    public MemberDTO getById(UUID id){
        MemberEntity memberEntity = memberRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "id is not found"));
        return memberMapper.entityToDto(memberEntity);
    }

    public MemberDTO updateById(UUID id , MemberDTO memberDTO){
        MemberEntity memberEntity = memberRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "id is not found"));
        memberEntity.setName(memberDTO.getName());
        memberEntity.setAge(memberDTO.getAge());
        memberEntity.setMembershipType(memberDTO.getMembershipType());
        memberRepository.save(memberEntity);
        return memberMapper.entityToDto(memberEntity);
    }


    public List<MemberDTO> getAll(){
        List<MemberEntity> entities = memberRepository.findAll();
        List<MemberDTO> dtos = new ArrayList<>();
        for(MemberEntity entity : entities){
            MemberDTO memberDTO = memberMapper.entityToDto(entity);
            dtos.add(memberDTO);
        }
        return dtos;
    }
}
