package com.example.studentweb.controller;

import com.example.studentweb.dao.StudyGroupRepository;
import com.example.studentweb.entity.StudyGroup;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Контроллер работы с учебными группами.
 */
@Controller
public class StudyGroupController {

    private final StudyGroupRepository repository;

    public StudyGroupController(StudyGroupRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/listGroups")
    public String list(Model model) {
        model.addAttribute("groups", repository.findAll());
        return "list-groups";
    }

    @GetMapping("/addGroupForm")
    public String addForm(Model model) {
        model.addAttribute("group", new StudyGroup());
        return "add-group-form";
    }

    @PostMapping("/saveGroup")
    public String save(@ModelAttribute("group") StudyGroup group) {
        repository.save(group);
        return "redirect:/listGroups";
    }

    @GetMapping("/showGroupUpdateForm")
    public String updateForm(@RequestParam("groupId") Long id, Model model) {
        model.addAttribute("group", repository.findById(id).orElseThrow());
        return "add-group-form";
    }

    @GetMapping("/deleteGroup")
    public String delete(@RequestParam("groupId") Long id) {
        repository.deleteById(id);
        return "redirect:/listGroups";
    }
}
