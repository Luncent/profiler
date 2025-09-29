package by.javaguru.profiler.usecasses.dto;

import by.javaguru.profiler.usecasses.annotation.PhoneCodeValidation;
import by.javaguru.profiler.usecasses.util.ValidationConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import org.hibernate.validator.constraints.Length;

@Builder(setterPrefix = "with")
public record ContactsRequestDto(
        @NotNull(message = "Phone code Id must not be null") @Schema(defaultValue = "1", description = "Phone code Id")
                @PhoneCodeValidation
                Long phoneCodeId,
        @Length(max = 25, message = "The phone number is too long, the max number of symbols is 25") @Schema(defaultValue = "291112233", description = "Phone number")
                @NotBlank(message = "Phone number must not be blank")
                @Pattern(regexp = ValidationConstants.PHONE_NUMBER_REGEX, message = "Invalid phone number")
                String phoneNumber,
        @Length(max = 50, message = "The email is too long, the max number of symbols is 50") @Schema(defaultValue = "user@gmail.com", description = "Email")
                @NotBlank(message = "Email number must not be blank")
                @Pattern(regexp = ValidationConstants.EMAIL_REGEX, message = "Invalid email")
                String email,
        @Length(max = 50, message = "The skype is too long, the max number of symbols is 50") @Schema(defaultValue = "live:irina_18", description = "Skype")
                @NotBlank(message = "Skype number must not be blank")
                @Pattern(regexp = ValidationConstants.SKYPE_REGEX, message = "Invalid skype")
                String skype,
        @Length(max = 225, message = "The linkedin is too long, the max number of symbols is 225") @Schema(defaultValue = "https://www.linkedin.com/example", description = "Linkedin")
                @NotBlank(message = "Linkedin number must not be blank")
                @Pattern(regexp = ValidationConstants.LINKEDIN_REGEX, message = "Invalid linkedin")
                String linkedin,
        @Length(max = 225, message = "The portfolio is too long, the max number of symbols is 225") @Schema(defaultValue = "https://www.example.com/", description = "Portfolio")
                @NotBlank(message = "Portfolio number must not be blank")
                @Pattern(regexp = ValidationConstants.PORTFOLIO_REGEX, message = "Invalid portfolio")
                String portfolio) {}
