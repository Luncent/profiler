package by.javaguru.profiler.usecasses.annotation;

import by.javaguru.profiler.usecasses.LanguageService;
import by.javaguru.profiler.usecasses.dto.CvLanguageRequestDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.List;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class LanguageListValidator implements ConstraintValidator<LanguageListValidation, List<CvLanguageRequestDto>> {

    private final LanguageService languageService;

    @Override
    public boolean isValid(List<CvLanguageRequestDto> languagesDto, ConstraintValidatorContext context) {
        if (languagesDto == null || languagesDto.isEmpty()) {
            return true;
        }
        List<Long> languagesId =
                languagesDto.stream().map(CvLanguageRequestDto::id).toList();
        return languageService.isLanguagesExistByIds(languagesId);
    }
}
