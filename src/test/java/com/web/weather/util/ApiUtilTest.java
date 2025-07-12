package com.web.weather.util;

import com.web.weather.openWeatherApi.util.ApiUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
@TestPropertySource(properties = "api.key.path=C:/Users/Opop/Desktop")
public class ApiUtilTest {

    @Autowired
    private ApiUtil apiUtil;

    @Test
    public void testGetApiKey() throws Exception {
        String expectedApiKey = "9421047e354c54ad5955c48120d7f05f"; // Замените на ожидаемое значение
        assertThat(apiUtil.getApiKey()).isEqualTo(expectedApiKey);
    }
}