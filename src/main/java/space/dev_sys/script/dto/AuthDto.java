package space.dev_sys.script.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AuthDto(
                        @NotNull
                        @NotBlank
                        @Size(min = 0, max = 70)
                        String key,
                        String content) {
                }
