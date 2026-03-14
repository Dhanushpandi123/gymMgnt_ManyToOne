package com.gym.Management.repository;

import com.gym.Management.entity.TrainerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TrainerRepository extends JpaRepository<TrainerEntity , UUID> {
}
