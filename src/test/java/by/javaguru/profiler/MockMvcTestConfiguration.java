package by.javaguru.profiler;

import by.javaguru.profiler.usecasses.AboutService;
import by.javaguru.profiler.usecasses.AdditionalInformationService;
import by.javaguru.profiler.usecasses.CompetenceService;
import by.javaguru.profiler.usecasses.CountryService;
import by.javaguru.profiler.usecasses.CurriculumVitaeService;
import by.javaguru.profiler.usecasses.ImageService;
import by.javaguru.profiler.usecasses.ImageValidationService;
import by.javaguru.profiler.usecasses.IndustryService;
import by.javaguru.profiler.usecasses.InstitutionService;
import by.javaguru.profiler.usecasses.LanguageService;
import by.javaguru.profiler.usecasses.PhoneCodeService;
import by.javaguru.profiler.usecasses.PositionService;
import by.javaguru.profiler.usecasses.SkillService;
import by.javaguru.profiler.usecasses.UserProfileService;
import by.javaguru.profiler.usecasses.impl.ContactsServiceImpl;
import by.javaguru.profiler.usecasses.impl.EducationServiceImp;
import by.javaguru.profiler.usecasses.util.AuthService;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;

@TestConfiguration
public class MockMvcTestConfiguration {
    @MockBean
    private AboutService aboutService;

    @MockBean
    private AdditionalInformationService additionalInformationService;

    @MockBean
    private AuthService authService;

    @MockBean
    private CompetenceService competenceService;

    @MockBean
    private ContactsServiceImpl contactsService;

    @MockBean
    private CountryService countryService;

    @MockBean
    private CurriculumVitaeService curriculumVitaeService;

    @MockBean
    private ImageService imageService;

    @MockBean
    private ImageValidationService imageValidationService;

    @MockBean
    private IndustryService industryService;

    @MockBean
    private InstitutionService institutionService;

    @MockBean
    private LanguageService languageService;

    @MockBean
    private PhoneCodeService phoneCodeService;

    @MockBean
    private PositionService positionService;

    @MockBean
    private SkillService skillService;

    @MockBean
    private UserProfileService userProfileService;

    @MockBean
    private EducationServiceImp educationService;
}
