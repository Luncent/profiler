package by.javaguru.profiler.usecasses.dto;

import by.javaguru.profiler.usecasses.util.ValidationConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import org.hibernate.validator.constraints.Length;

@Builder(setterPrefix = "with")
public record AboutRequestDto(
        @NotNull(message = "Description must not be null") @Pattern(
                        regexp = ValidationConstants.REGEXP_VALIDATE_SIXTH_PAGE_TEXT_FIELDS,
                        message = "Invalid description")
                @Length(max = 450, message = "Description is too long, the max number of symbols is 450") @Schema(defaultValue = "Description", description = "Description")
                String description,
        @Length(max = 255, message = "Self Presentation URL is too long, the max number of symbols is 255") @Schema(defaultValue = "http://example.com/link", description = "Self Presentation URL")
                String selfPresentation) {}
