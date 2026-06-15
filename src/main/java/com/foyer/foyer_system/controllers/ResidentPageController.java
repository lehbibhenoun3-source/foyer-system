package com.foyer.foyer_system.controllers;

import com.foyer.foyer_system.services.AffectationService;
import com.foyer.foyer_system.services.RoomService;
import com.foyer.foyer_system.services.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/resident")
public class ResidentPageController {

    private final StudentService studentService;
    private final RoomService roomService;
    private final AffectationService affectationService;

    @GetMapping("/dashboard")
    public String residentDashboard(){
        return "resident-dashboard";
    }

    @GetMapping("/students")
    public String residentStudents(Model model) {

        model.addAttribute(
                "students",
                studentService.getAllStudents()
        );

        return "resident-students";
    }

    @GetMapping("/rooms")
    public String residentRooms(Model model) {

        model.addAttribute(
                "rooms",
                roomService.getAllRooms()
        );

        return "resident-rooms";
    }

    @GetMapping("/affectations")
    public String residentAffectations(Model model) {

        model.addAttribute(
                "affectations",
                affectationService.getAllAffectations()
        );

        return "resident-affectation";
    }
}
