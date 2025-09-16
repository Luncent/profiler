package by.javaguru.profiler.usecasses.impl;

import static by.javaguru.profiler.util.PhoneCodeTestData.createPhoneCode;
import static by.javaguru.profiler.util.PhoneCodeTestData.createPhoneCodeDto;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import by.javaguru.profiler.persistence.model.PhoneCode;
import by.javaguru.profiler.persistence.repository.PhoneCodeRepository;
import by.javaguru.profiler.usecasses.dto.PhoneCodeDto;
import by.javaguru.profiler.usecasses.mapper.PhoneCodeMapper;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PhoneCodeServiceImplTest {

    @Mock
    private PhoneCodeMapper phoneCodeMapper;

    @Mock
    private PhoneCodeRepository phoneCodeRepository;

    @InjectMocks
    private PhoneCodeServiceImpl phoneCodeService;

    @Test
    void shouldReturnNotEmptyPhoneCodeDtoListWhenGettingPhoneCodeList() {
        List<PhoneCode> phoneCodeList = List.of(createPhoneCode());
        List<PhoneCodeDto> phoneCodeDtoList =
                List.of(createPhoneCodeDto(1L, 375).build());

        when(phoneCodeRepository.findAll()).thenReturn(phoneCodeList);
        when(phoneCodeMapper.toDto(phoneCodeList)).thenReturn(phoneCodeDtoList);

        List<PhoneCodeDto> responseList = phoneCodeService.getPhoneCodes();
        assertEquals(1, responseList.size());
    }
}
