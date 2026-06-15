package com.foyer.foyer_system.controllers;

import com.foyer.foyer_system.entities.RoomType;
import com.foyer.foyer_system.services.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class RechercheRoom {

    private final RoomService roomService;

    @GetMapping("/rooms/search")
    public String searchRooms(
            @RequestParam(required = false) RoomType type,
            @RequestParam(required = false) Integer floor,
            Model model) {

        model.addAttribute(
                "rooms",
                roomService.search(type, floor)
        );

        return "Rooms";
    }
}
