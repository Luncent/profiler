package by.javaguru.profiler.api.controllers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import by.javaguru.profiler.MockMvcTest;
import by.javaguru.profiler.usecasses.PhoneCodeService;
import by.javaguru.profiler.usecasses.dto.PhoneCodeDto;
import by.javaguru.profiler.util.PhoneCodeTestData;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

@MockMvcTest
class PhoneCodeApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private PhoneCodeService phoneCodeService;

    @Test
    void shouldReturn200AndContentTypeJsonWhenGettingPhoneCodeList() throws Exception {
        List<PhoneCodeDto> PhoneCodeDtoList = PhoneCodeTestData.createPhoneCodeDtoList();
        String expectedJson = objectMapper.writeValueAsString(PhoneCodeDtoList);

        when(phoneCodeService.getPhoneCodes()).thenReturn(PhoneCodeDtoList);

        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.get(PhoneCodeTestData.PHONE_CODE_URL_TEMPLATE))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andReturn();

        String resultJson = mvcResult.getResponse().getContentAsString();
        assertEquals(expectedJson, resultJson);
    }

    @Test
    void shouldReturnExpectedPhoneCodeResponse() throws Exception {
        List<PhoneCodeDto> PhoneCodeDtoList = PhoneCodeTestData.createPhoneCodeDtoList();
        PhoneCodeDto expectedPhoneCodeDto = PhoneCodeDtoList.get(0);

        when(phoneCodeService.getPhoneCodes()).thenReturn(PhoneCodeDtoList);

        mockMvc.perform(MockMvcRequestBuilders.get(PhoneCodeTestData.PHONE_CODE_URL_TEMPLATE))
                .andDo(print())
                .andExpect(jsonPath("$[0].id").value(expectedPhoneCodeDto.id()))
                .andExpect(status().isOk());
    }

    @Test
    void shouldInvokePhoneCodeServiceAndReturn200WhenGettingPhoneCodeList() throws Exception {
        List<PhoneCodeDto> PhoneCodeDtoList = PhoneCodeTestData.createPhoneCodeDtoList();

        when(phoneCodeService.getPhoneCodes()).thenReturn(PhoneCodeDtoList);

        mockMvc.perform(MockMvcRequestBuilders.get(PhoneCodeTestData.PHONE_CODE_URL_TEMPLATE));

        verify(phoneCodeService, times(1)).getPhoneCodes();
    }
}
