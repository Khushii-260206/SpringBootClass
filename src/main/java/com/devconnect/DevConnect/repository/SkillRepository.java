package com.devconnect.DevConnect.repository;

import com.devconnect.DevConnect.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

/*
Used to turn the skillIds a client sends into real Skill rows (findAllById).
 */
public interface SkillRepository extends JpaRepository<Skill, Long> {
}
