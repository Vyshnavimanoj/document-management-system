package authservice.controller;
import authservice.model.User;
import authservice.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody User user) {

        return authService.register(user);
    }
    @PostMapping("/login")
    public String login(@RequestBody User user) {

        return authService.login(user);
    }
}