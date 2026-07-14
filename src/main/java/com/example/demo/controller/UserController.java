package com.example.demo.controller;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
@Controller
public class UserController {
    private final UserService service;
    public UserController(UserService service){this.service=service;}
    @GetMapping("/register") public String registerPage(Model model){model.addAttribute("user",new User());return "register";}
    @PostMapping("/register") public String register(@Valid @ModelAttribute User user,BindingResult result,Model model){if(service.emailExists(user.getEmail()))result.rejectValue("email","duplicate","Email is already registered");if(result.hasErrors())return "register";service.register(user);model.addAttribute("success","Registration successful. Please login.");model.addAttribute("email",user.getEmail());return "login";}
    @GetMapping("/login") public String loginPage(HttpSession session){if(session.getAttribute("user")!=null)return "redirect:/home";return "login";}
    @PostMapping("/login") public String login(@RequestParam String email,@RequestParam String password,HttpSession session,Model model){User user=service.login(email,password);if(user==null){model.addAttribute("error","Invalid email or password");model.addAttribute("email",email);return "login";}session.setAttribute("user",user);return "redirect:/home";}
    @GetMapping("/logout") public String logout(HttpSession session){session.invalidate();return "redirect:/login";}
}
