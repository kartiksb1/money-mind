package com.moneymind.controller;

import com.moneymind.dto.DashboardDto;
import com.moneymind.entity.User;
import com.moneymind.service.AnalyticsService;
import com.moneymind.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService analyticsService;
    private final AuthService authService;

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardDto> getDashboard(Authentication auth) {
        User user = authService.getUserByEmail(auth.getName());
        return ResponseEntity.ok(analyticsService.getDashboard(user));
    }

    @GetMapping("/categories")
    public ResponseEntity<List<Object[]>> getCategoryDistribution(
            Authentication auth,
            @RequestParam(defaultValue = "monthly") String period) {
        User user = authService.getUserByEmail(auth.getName());
        return ResponseEntity.ok(analyticsService.getCategoryDistribution(user.getId(), period));
    }
}
