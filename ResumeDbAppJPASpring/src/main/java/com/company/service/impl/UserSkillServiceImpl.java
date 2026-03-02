package com.company.service.impl;

import com.company.entity.UserSkill;
import com.company.repository.UserSkillRepository;
import com.company.service.inter.UserSkillServiceInter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;

@Service
@Transactional
public class UserSkillServiceImpl implements UserSkillServiceInter {

    @Autowired
    private UserSkillRepository userSkillRepository;

    @Override
    public List<UserSkill> getAllSkillByUserId(Integer userId) {
        if (userId == null) {
            return List.of();
        }
        return userSkillRepository.findByUserId(userId);
    }

    @Override
    public boolean updateSkillsByUserId(Integer userId, List<UserSkill> skills) {
        if (userId == null) {
            return false;
        }

        userSkillRepository.deleteByUserId(userId);

        if (skills != null && !skills.isEmpty()) {
            userSkillRepository.saveAll(skills);
        }

        return true;
    }

    @Override
    public boolean addUserSkill(UserSkill us) {
        if (us == null || us.getUser() == null || us.getSkill() == null) {
            return false;
        }
        userSkillRepository.save(us);
        return true;
    }

    @Override
    public boolean removeUserSkill(Integer id) {
        if (id == null || !userSkillRepository.existsById(id)) {
            return false;
        }
        userSkillRepository.deleteById(id);
        return true;
    }
}
