package com.srilakshmi.placementtracker.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.srilakshmi.placementtracker.model.Skill;

@Service
public class SkillService {
    public List<Skill> skills = new ArrayList<>();

    public List<Skill> getSkills() {
        return skills;
    }

    public String addSkills(Skill skill) {
        skills.add(skill);
        return "Skils added Successfully";
    }

    public String deleteSkill(int id) {

        for (Skill skill : skills) {

            if (skill.getId() == id) {

                skills.remove(skill);

                return "Skill Deleted Successfully";
            }
        }

        return "Skill Not Found";
    }

}
