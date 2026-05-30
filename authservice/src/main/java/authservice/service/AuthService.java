package authservice.service;

import authservice.model.User;
import authservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public String register(User user) {
        userRepository.save(user);
        return "User Registered Successfully";
    }

    public String login(User user) {
        try {
            Optional<User> existingUser = userRepository.findFirstByEmail(user.getEmail());

            if (existingUser.isEmpty()) {
                return "User Not Found";
            }

            if (existingUser.get().getPassword().equals(user.getPassword())) {
                return "Login Successful";
            } else {
                return "Invalid Password";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }
}