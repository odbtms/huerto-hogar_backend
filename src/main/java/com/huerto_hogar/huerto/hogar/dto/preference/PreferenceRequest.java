package com.huerto_hogar.huerto.hogar.dto.preference;

import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PreferenceRequest {
    
    @Pattern(regexp = "light|dark", message = "El tema debe ser: light o dark")
    private String theme;
}
