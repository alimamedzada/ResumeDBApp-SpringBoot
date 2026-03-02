/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.repository;

import com.company.entity.UserSkill;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Asus
 */
public interface UserSkillRepository extends JpaRepository<UserSkill, Integer> {

    List<UserSkill> findByUserId(Integer userId);

    List<UserSkill> findBySkillId(Integer skillId);

    UserSkill findByUserIdAndSkillId(Integer userId, Integer skillId);

    void deleteByUserId(Integer userId);

}
