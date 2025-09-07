package com.rvcoder.spring_security_jwt.dto;

import com.rvcoder.spring_security_jwt.enums.RoleTypes;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import org.hibernate.annotations.NaturalId;

public record UserDetailsRegisterDto(
        @Pattern(regexp = "^(?=.{3,30}$)(?!.*[_.]{2})[A-Za-z0-9._]+$",
                message = """
                        The username must:
                        - Contain only alphabets, digits, dot, or underscore.
                        - Cannot have consecutive dots/underscores.
                        - Length: 3 to 30 characters.""")
         String userName,
         @Email
         @NaturalId(mutable = true)
         String email,
         @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&-+=()])(?=\\S+$).{8,20}$", message = """
            The password must:
            - Contain at least one digit (0-9).
            - Contain at least one lowercase letter (a-z).
            - Contain at least one uppercase letter (A-Z).
            - Contain at least one special character from the set: @#$%^&-+=().
            - Be between 8 and 20 characters long.
            """)
         String userPassword,
         @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = """
                 The phone number must:
                 - Contain only digits.
                 - Have a length of 10 to 15 digits.
                 - May start with a '+'.""")
         Long phoneNumber,

         RoleTypes roleTypes
) {
}
