package by.javaguru.profiler.util;

import by.javaguru.profiler.persistence.model.Contacts;
import by.javaguru.profiler.persistence.model.PhoneCode;
import by.javaguru.profiler.usecasses.dto.ContactsRequestDto;
import by.javaguru.profiler.usecasses.dto.ContactsResponseDto;
import java.util.Collections;
import java.util.Map;

public class ContactsTestData {

    public static final String CONTACTS_URL_TEMPLATE =
            String.format("/api/v1/cvs/%s/contact", ContactsTestData.CV_UUID);
    private static final String DEFAULT_PHONENUMBER = "291112233";
    public static final String CV_UUID = "0a5a28ca-e960-420c-af53-50e6f6e80bf2";
    private static final String DEFAULT_EMAIL = "user@gmail.com";
    private static final String DEFAULT_SKYPE = "live:irina_18";
    private static final String DEFAULT_LINKEDIN = "https://www.linkedin.com/example";
    private static final String DEFAULT_PORTFOLIO = "https://www.example.com/";
    public static final long PHONE_CODE_ID = 3;
    private static final int PHONE_CODE = 380;
    private static final Map<Long, Integer> PHONE_CODE_MAP = Collections.singletonMap(PHONE_CODE_ID, PHONE_CODE);

    private ContactsTestData() {}

    public static Contacts.ContactsBuilder createContacts() {
        return Contacts.builder()
                .withId(1L)
                .withPhoneCode(getPhoneCode())
                .withPhoneNumber(DEFAULT_PHONENUMBER)
                .withEmail(DEFAULT_EMAIL)
                .withSkype(DEFAULT_SKYPE)
                .withLinkedin(DEFAULT_LINKEDIN)
                .withPortfolio(DEFAULT_PORTFOLIO);
    }

    public static ContactsResponseDto.ContactsResponseDtoBuilder createContactsResponseDto() {
        return ContactsResponseDto.builder()
                .withPhoneCodeId(PHONE_CODE_ID)
                .withPhoneCode(PHONE_CODE)
                .withPhoneNumber(DEFAULT_PHONENUMBER)
                .withEmail(DEFAULT_EMAIL)
                .withSkype(DEFAULT_SKYPE)
                .withLinkedin(DEFAULT_LINKEDIN)
                .withPortfolio(DEFAULT_PORTFOLIO);
    }

    public static ContactsRequestDto.ContactsRequestDtoBuilder createContactsRequestDto() {
        return ContactsRequestDto.builder()
                .withPhoneCodeId(PHONE_CODE_ID)
                .withPhoneNumber(DEFAULT_PHONENUMBER)
                .withEmail(DEFAULT_EMAIL)
                .withSkype(DEFAULT_SKYPE)
                .withLinkedin(DEFAULT_LINKEDIN)
                .withPortfolio(DEFAULT_PORTFOLIO);
    }

    public static PhoneCode getPhoneCode() {
        PhoneCode phoneCode = new PhoneCode();
        phoneCode.setId(PHONE_CODE_ID);
        phoneCode.setCode(PHONE_CODE_MAP.get(phoneCode.getId()));
        return phoneCode;
    }
}
