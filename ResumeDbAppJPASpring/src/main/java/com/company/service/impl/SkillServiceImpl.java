/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.service.impl;

import com.company.entity.Skill;
import com.company.repository.SkillRepository;
import com.company.service.inter.SkillServiceInter;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Asus
 */
@Service
@Transactional
public class SkillServiceImpl implements SkillServiceInter {

    @Autowired
    private SkillRepository skillRepository;

    @Override
    public List<Skill> getAllSkills() {
        return skillRepository.findAll();
    }

    @Override
    public boolean updateSkill(Skill s) {
        skillRepository.save(s);
        return true;
    }

    @Override
    public boolean removeSkill(Integer id) {
        skillRepository.deleteById(id);
        return true;
    }

    @Override
    public boolean addSkill(Skill s) {
        skillRepository.save(s);
        return true;
    }
}
