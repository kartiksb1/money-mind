package com.moneymind.controller;

import com.moneymind.dto.RecommendationRequest;
import com.moneymind.dto.RecommendationResponse;
import com.moneymind.engine.RecommendationEngine;
import com.moneymind.entity.User;
import com.moneymind.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/recommendations")
@RequiredArgsConstructor
public class RecommendationController {

    private final RecommendationEngine recommendationEngine;
    private final AuthService authService;

    @PostMapping("/calculate")
    public ResponseEntity<RecommendationResponse> calculate(
            Authentication auth,
            @Valid @RequestBody RecommendationRequest request) {
        User user = authService.getUserByEmail(auth.getName());
        RecommendationResponse response = recommendationEngine.recommend(request, user.getId());
        return ResponseEntity.ok(response);
    }
}
