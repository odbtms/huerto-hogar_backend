package com.huerto_hogar.huerto.hogar.service;

import com.huerto_hogar.huerto.hogar.dto.preference.PreferenceRequest;
import com.huerto_hogar.huerto.hogar.dto.preference.PreferenceResponse;
import com.huerto_hogar.huerto.hogar.model.Theme;
import com.huerto_hogar.huerto.hogar.model.User;
import com.huerto_hogar.huerto.hogar.model.UserPreference;
import com.huerto_hogar.huerto.hogar.repository.UserPreferenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PreferenceService {

    private final UserPreferenceRepository preferenceRepository;

    public PreferenceResponse getPreferences(User user) {
        Optional<UserPreference> preference = preferenceRepository.findByUser(user);
        String theme = preference.map(p -> p.getTheme().getValue()).orElse("light");
        
        return PreferenceResponse.builder()
                .theme(theme)
                .build();
    }

    @Transactional
    public PreferenceResponse updatePreferences(User user, PreferenceRequest request) {
        UserPreference preference = preferenceRepository.findByUser(user)
                .orElseGet(() -> UserPreference.builder()
                        .user(user)
                        .theme(Theme.LIGHT)
                        .build());

        if (request.getTheme() != null) {
            preference.setTheme(Theme.fromValue(request.getTheme()));
        }

        preferenceRepository.save(preference);

        return PreferenceResponse.builder()
                .theme(preference.getTheme().getValue())
                .build();
    }
}
