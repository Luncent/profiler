package by.javaguru.profiler.usecasses.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;
import lombok.Builder;

@Builder(setterPrefix = "with")
public record AdditionalInformationDto(
        @Size(max = 150, message = "information length should not be over 150 symbols")
                @NotNull(message = "information not present") @Schema(defaultValue = "hates javascript", description = "Additional info")
                String additionalInfo,
        @Size(max = 100, message = "hobby length should not be over 100 symbols")
                @Schema(defaultValue = "table tennis", description = "Hobby")
                String hobby,
        @Valid List<AwardDto> awards) {}
