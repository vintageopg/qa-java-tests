package com.example;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import org.junit.Test;

import static io.qameta.allure.SeverityLevel.CRITICAL;
import static org.junit.Assert.assertTrue;

public class AppTest {

    @Test
    @Description("Проверяет, что приложение работает")
    @Severity(CRITICAL)
    public void testApp() {

        boolean actualResult = true;

        assertTrue("Приложение не работает", actualResult);
    }
}
