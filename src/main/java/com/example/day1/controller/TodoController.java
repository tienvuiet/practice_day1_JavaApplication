package com.example.day1.controller;


import com.example.day1.service.IAnimalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping
@RequiredArgsConstructor
public class TodoController {
    private final IAnimalService animalService;
    @GetMapping
    public String home(Model model){
        model.addAttribute("todos", animalService.getAllTodo());
      return "home";
    }
}
