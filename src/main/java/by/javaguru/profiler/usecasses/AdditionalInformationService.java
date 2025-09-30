package by.javaguru.profiler.usecasses;

import by.javaguru.profiler.usecasses.dto.AdditionalInformationDto;

public interface AdditionalInformationService {

    AdditionalInformationDto save(AdditionalInformationDto request, String cvUuid);

    AdditionalInformationDto update(AdditionalInformationDto request, String cvUuid);

    AdditionalInformationDto findByCvUuid(String cvUuid);

    void deleteByCvUuid(String cvUuid);
}
