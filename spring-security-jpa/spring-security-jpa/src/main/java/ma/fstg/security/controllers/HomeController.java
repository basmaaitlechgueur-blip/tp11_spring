package ma.fstg.security.controllers;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/login")
    public String login() {
        return "login";   // → templates/login.html
    }

    @GetMapping("/home")
    public String home(Authentication auth, Model model) {
        model.addAttribute("username", auth.getName());
        model.addAttribute("roles", auth.getAuthorities());
        return "home";    // → templates/home.html
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Authentication auth, Model model) {
        model.addAttribute("username", auth.getName());
        return "admin";   // → templates/admin.html
    }

    @GetMapping("/user/dashboard")
    public String userDashboard(Authentication auth, Model model) {
        model.addAttribute("username", auth.getName());
        return "user";    // → templates/user.html
    }
}