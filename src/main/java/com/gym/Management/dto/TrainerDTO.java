package com.gym.Management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrainerDTO {

    private UUID id;
    private String name;
    private String specialization;
    private String experience;

    private List<MemberDTO> memberEntity;
}
