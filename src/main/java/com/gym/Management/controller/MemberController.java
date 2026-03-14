package com.gym.Management.controller;

import com.gym.Management.dto.MemberDTO;
import com.gym.Management.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @GetMapping("/member/{id}")
    public ResponseEntity<MemberDTO> getById(@PathVariable UUID id){
        return ResponseEntity.ok(memberService.getById(id));
    }
    @PutMapping("/member/{id}")
    public ResponseEntity<MemberDTO> updateById(@PathVariable UUID id, @RequestBody MemberDTO memberDTO){
        return ResponseEntity.ok(memberService.updateById(id, memberDTO));
    }
    @GetMapping("/member")
    public ResponseEntity<List<MemberDTO>> getAll(){
        return ResponseEntity.ok(memberService.getAll());
    }

}
