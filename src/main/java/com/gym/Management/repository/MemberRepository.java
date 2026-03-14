package com.gym.Management.repository;

import com.gym.Management.entity.MemberEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MemberRepository extends JpaRepository<MemberEntity , UUID> {
}
