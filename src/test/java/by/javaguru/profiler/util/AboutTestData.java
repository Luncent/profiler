package by.javaguru.profiler.util;

import by.javaguru.profiler.persistence.model.About;
import by.javaguru.profiler.usecasses.dto.AboutRequestDto;
import by.javaguru.profiler.usecasses.dto.AboutResponseDto;

public final class AboutTestData {

    public static final String ABOUT_URL_TEMPLATE = String.format("/api/v1/cvs/%s/about", AboutTestData.CV_UUID);
    private static final Long DEFAULT_ID = 1L;
    public static final String CV_UUID = "0a5a28ca-e960-420c-af53-50e6f6e80bf2";
    private static final String DEFAULT_DESCRIPTION = "Test description";
    private static final String DEFAULT_LINK = "https://www.example.com/";

    private AboutTestData() {}

    public static About.AboutBuilder createAbout() {
        return About.builder()
                .withId(DEFAULT_ID)
                .withDescription(DEFAULT_DESCRIPTION)
                .withSelfPresentation(DEFAULT_LINK);
    }

    public static AboutResponseDto.AboutResponseDtoBuilder createAboutResponseDto() {
        return AboutResponseDto.builder().withDescription(DEFAULT_DESCRIPTION).withSelfPresentation(DEFAULT_LINK);
    }

    public static AboutRequestDto.AboutRequestDtoBuilder createAboutRequestDto() {
        return AboutRequestDto.builder().withDescription(DEFAULT_DESCRIPTION).withSelfPresentation(DEFAULT_LINK);
    }
}
