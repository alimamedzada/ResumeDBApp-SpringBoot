/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.service.inter;

import com.company.entity.Skill;
import java.util.List;

/**
 *
 * @author Asus
 */
public interface SkillServiceInter {

    public List<Skill> getAllSkills();

    public boolean updateSkill(Skill s);

    public boolean removeSkill(Integer id);

    public boolean addSkill(Skill s);

}
