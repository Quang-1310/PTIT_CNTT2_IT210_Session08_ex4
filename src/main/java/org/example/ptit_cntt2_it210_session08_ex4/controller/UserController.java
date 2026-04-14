package org.example.ptit_cntt2_it210_session08_ex4.controller;


import jakarta.validation.Valid;
import org.example.ptit_cntt2_it210_session08_ex4.model.dto.UserDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    @GetMapping("/register")
    public String registerView(Model model) {
        model.addAttribute("userDto", new UserDto());
        return "register-form";
    }

    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("userDto") UserDto userDto, BindingResult result) {

        if (result.hasErrors()) {
            return "register-form";
        }
        return "register-form";
    }
}