package com.huerto_hogar.huerto.hogar.controller;

import com.huerto_hogar.huerto.hogar.dto.preference.PreferenceRequest;
import com.huerto_hogar.huerto.hogar.dto.preference.PreferenceResponse;
import com.huerto_hogar.huerto.hogar.model.User;
import com.huerto_hogar.huerto.hogar.service.PreferenceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/preferences")
@RequiredArgsConstructor
public class PreferenceController {

    private final PreferenceService preferenceService;

    @GetMapping
    public ResponseEntity<PreferenceResponse> getPreferences(@AuthenticationPrincipal User user) {
        PreferenceResponse preferences = preferenceService.getPreferences(user);
        return ResponseEntity.ok(preferences);
    }

    @PutMapping
    public ResponseEntity<PreferenceResponse> updatePreferences(
            @AuthenticationPrincipal User user,
            @Valid @RequestBody PreferenceRequest request) {
        PreferenceResponse preferences = preferenceService.updatePreferences(user, request);
        return ResponseEntity.ok(preferences);
    }
}
