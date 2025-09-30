package by.javaguru.profiler.util;

import by.javaguru.profiler.persistence.model.AdditionalInformation;
import by.javaguru.profiler.persistence.model.Award;
import by.javaguru.profiler.usecasses.dto.AdditionalInformationDto;
import by.javaguru.profiler.usecasses.dto.AwardDto;

import java.time.YearMonth;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class AdditionalInformationTestData {

    public static final String CV_ADDITIONAL_INFO_URL_TEMPLATE =
            String.format("/api/v1/cvs/%s/additional-information", CurriculumVitaeTestData.CV_UUID);

    public static AdditionalInformation createValidAdditionalInformation() {
        return AdditionalInformation.builder()
                .withAdditionalInfo("Additional information")
                .withHobby("Hobby")
                .withAwards(createValidAwards(2))
                .build();
    }

    public static AdditionalInformationDto createValidAdditionalInformationDto() {
        return AdditionalInformationDto.builder()
                .withAdditionalInfo("Additional information")
                .withHobby("Hobby")
                .withAwards(createValidAwardDtos(2))
                .build();
    }

    public static AdditionalInformationDto createNotValidAdditionalInformationDto() {
        String tooLongHobby = generateLongString(100);
        return AdditionalInformationDto.builder()
                .withAdditionalInfo("Additional information")
                .withHobby(tooLongHobby)
                .withAwards(createNotValidAwardDtos(2))
                .build();
    }

    public static List<Award> createValidAwards(int numberOfAwards) {
        return IntStream.range(0, numberOfAwards)
                .mapToObj(i -> createValidAward())
                .collect(Collectors.toList());
    }

    public static List<AwardDto> createValidAwardDtos(int numberOfAwards) {
        return IntStream.range(0, numberOfAwards)
                .mapToObj(i -> createValidAwardDto())
                .collect(Collectors.toList());
    }

    public static List<AwardDto> createNotValidAwardDtos(int numberOfAwards) {
        return IntStream.range(0, numberOfAwards)
                .mapToObj(i -> createNotValidAwardDto())
                .collect(Collectors.toList());
    }

    public static Award createValidAward() {
        return Award.builder()
                .withTitle("Award Title")
                .withDate(YearMonth.of(2020, 2))
                .withIssuer("Issuer")
                .withDescription("Award Description")
                .withLink("http://www.example.com/")
                .build();
    }

    public static AwardDto createValidAwardDto() {
        return AwardDto.builder()
                .withTitle("Award Title")
                .withDate(YearMonth.of(2020, 2))
                .withIssuer("Issuer")
                .withDescription("Award Description")
                .withLink("http://www.example.com/")
                .build();
    }

    public static AwardDto createNotValidAwardDto() {
        YearMonth notValidYearMonth = YearMonth.of(2100, 2);
        String tooLongTitle = generateLongString(30);
        return AwardDto.builder()
                .withTitle(tooLongTitle)
                .withDate(notValidYearMonth)
                .withIssuer("Issuer")
                .withDescription("Award Description")
                .withLink("http://www.example.com/")
                .build();
    }

    private static String generateLongString(Integer lengthToBeExceeded) {
        int timesToAppend = (lengthToBeExceeded / 10) + 1;
        StringBuilder stringBuilder = new StringBuilder();
        IntStream.range(0, timesToAppend).forEach(i -> stringBuilder.append("0123456789"));
        return stringBuilder.toString();
    }
}
