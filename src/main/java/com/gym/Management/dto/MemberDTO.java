package com.gym.Management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MemberDTO {

    private UUID id;
    private String name;
    private int  age;
    private String membershipType;


}
