
package com.reshmah.newsfeedservice.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(
        @NotBlank @Size(max = 50)
        @Pattern(regexp = "^[a-zA-Z0-9_]+$", message = "letters, digits and underscore only")
        String username,

        @NotBlank @Size(max = 100)
        String displayName
) {}