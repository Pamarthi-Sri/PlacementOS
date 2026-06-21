package com.srilakshmi.placementtracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.srilakshmi.placementtracker.model.Skill;
import com.srilakshmi.placementtracker.service.SkillService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/skills")
public class SkillController {
    @Autowired
    private SkillService skillService;

    @GetMapping
    public List<Skill> getSkills(){
        return skillService.getSkills();
    }
    @PostMapping
   public List<Skill> addSkill(@RequestBody Skill skill){
    skillService.addSkills(skill);
    return skillService.getSkills();
}
    @DeleteMapping("/{id}")
    public String deleteSkill(@PathVariable int id){
        return skillService.deleteSkill(id);

    }
}
