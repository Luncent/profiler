package by.javaguru.profiler.usecasses;

import by.javaguru.profiler.usecasses.dto.AboutRequestDto;
import by.javaguru.profiler.usecasses.dto.AboutResponseDto;

public interface AboutService {

    AboutResponseDto save(AboutRequestDto aboutRequestDto, String cvUuid);

    AboutResponseDto getAboutByCvUuid(String cvUuid);

    AboutResponseDto update(AboutRequestDto request, String cvUuid);

    void deleteAboutByCvUuid(String cvUuid);
}
