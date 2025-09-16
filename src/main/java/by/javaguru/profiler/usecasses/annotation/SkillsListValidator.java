package by.javaguru.profiler.usecasses.annotation;

import by.javaguru.profiler.usecasses.SkillService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.List;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class SkillsListValidator implements ConstraintValidator<SkillsListValidation, List<Long>> {

    private final SkillService skillsService;

    @Override
    public boolean isValid(List<Long> skillsId, ConstraintValidatorContext context) {
        if (skillsId == null || skillsId.isEmpty()) {
            return true;
        }
        return skillsService.isSkillsExistByIds(skillsId);
    }
}
