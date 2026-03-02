package com.company.service.inter;

import com.company.entity.UserSkill;
import java.util.List;

public interface UserSkillServiceInter {

    List<UserSkill> getAllSkillByUserId(Integer userId);

    boolean updateSkillsByUserId(Integer userId, List<UserSkill> skills);

    boolean addUserSkill(UserSkill us);

    boolean removeUserSkill(Integer id);
}
