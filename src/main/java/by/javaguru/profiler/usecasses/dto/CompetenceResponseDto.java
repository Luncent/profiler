package by.javaguru.profiler.usecasses.dto;

import java.util.List;
import lombok.Builder;

@Builder(setterPrefix = "with")
public record CompetenceResponseDto(List<CvLanguageResponseDto> languages, List<SkillResponseDto> skills) {}
