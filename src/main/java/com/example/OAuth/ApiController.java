package com.example.OAuth;


import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {

    @GetMapping("/public/hello")
    public Map<String, String> publicEndpoint() {
        return Map.of(
                "message", "This is a public endpoint, no authentication required"
        );
    }

    @GetMapping("/user/profile")
    public Map<String, Object> userProfile(@AuthenticationPrincipal Jwt jwt) {
        return Map.of(
                "subject", jwt.getSubject(),
                "email", jwt.getClaim("email"),
                "roles", jwt.getClaim("roles"),
                "message", "This is a protected endpoint"
        );
    }

    @GetMapping("/admin/stats")
    public Map<String, String> adminEndpoint(@AuthenticationPrincipal Jwt jwt) {
        return Map.of(
                "message", "Admin only endpoint",
                "admin", jwt.getSubject()
        );
    }

    @PostMapping("/user/data")
    public Map<String, Object> createData(@RequestBody Map<String, Object> data,
                                          @AuthenticationPrincipal Jwt jwt) {
        return Map.of(
                "message", "Data created successfully",
                "createdBy", jwt.getSubject(),
                "data", data
        );
    }
}
