package com.hrms.service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;
import org.springframework.stereotype.Service;

import com.hrms.dto.LoginRequest;
import com.hrms.dto.LoginResponse;
import com.hrms.dto.RegisterRequest;
import com.hrms.entity.Role;
import com.hrms.entity.User;
import com.hrms.repository.UserRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public String register(RegisterRequest request) {

        if ("ADMIN".equals(request.getRole().name())) {

            Optional<User> adminUser =
                    userRepository.findByRole(request.getRole());

            if (adminUser.isPresent()) {
                return "Admin Already Exists";
            }
        }
        
        if(request.getRole() == Role.HR_RECRUITER &&
                userRepository.existsByRole(Role.HR_RECRUITER)) {

            return "HR Recruiter Already Exists";
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());

        userRepository.save(user);

        return "User Registered Successfully";
    }
    
    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(
                request.getEmail()
        ).orElse(null);

        if (user == null) {

            return new LoginResponse(
                    "User Not Found",
                    null,
                    null,
                    null
            );
        }

        if (!user.getPassword().equals(
                request.getPassword())) {

            return new LoginResponse(
                    "Invalid Password",
                    null,
                    null,
                    null
            );
        }

        return new LoginResponse(
                "Login Successful",
                user.getRole().name(),
                user.getId(),
                user.getName()
        );
    }
}
