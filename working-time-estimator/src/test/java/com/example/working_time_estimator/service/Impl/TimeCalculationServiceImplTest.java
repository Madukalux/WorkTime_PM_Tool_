package com.example.working_time_estimator.service.Impl;

import com.example.working_time_estimator.model.WorkSettings;
import com.example.working_time_estimator.util.TimeCalculationUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TimeCalculationServiceImplTest {

    private TimeCalculationServiceImpl service;
    private WorkSettings mockSettings;

    @BeforeEach
    void setUp() {
        service = new TimeCalculationServiceImpl();

        // Mock WorkSettings
        mockSettings = new WorkSettings();
        mockSettings.setWorkStart(LocalTime.of(8, 0)); // 08:00
        mockSettings.setWorkEnd(LocalTime.of(17, 0));  // 17:00
    }

    @Test
    void testCalculateEndDate() {
        try (MockedStatic<TimeCalculationUtil> utilities = Mockito.mockStatic(TimeCalculationUtil.class)) {

            // Mock working day and hours logic
            utilities.when(() -> TimeCalculationUtil.isWorkingDay(Mockito.any(LocalDate.class), Mockito.any()))
                    .thenAnswer(invocation -> {
                        LocalDate date = invocation.getArgument(0);
                        // Saturday and Sunday are non-working days
                        return !(date.getDayOfWeek().getValue() == 6 || date.getDayOfWeek().getValue() == 7);
                    });

            utilities.when(() -> TimeCalculationUtil.isWithinWorkingHours(Mockito.any(LocalDateTime.class), Mockito.any()))
                    .thenAnswer(invocation -> {
                        LocalDateTime dt = invocation.getArgument(0);
                        return !dt.toLocalTime().isBefore(mockSettings.getWorkStart())
                                && !dt.toLocalTime().isAfter(mockSettings.getWorkEnd());
                    });

            // Test scenarios
            Object[][] testCases = new Object[][]{
                    {LocalDateTime.of(2004,5,24,18,5), -5.5, LocalDateTime.of(2004,5,14,12,0)},
                    {LocalDateTime.of(2004,5,24,19,3), 44.723656, LocalDateTime.of(2004,7,27,13,47)},
                    {LocalDateTime.of(2004,5,24,18,3), -6.7470217, LocalDateTime.of(2004,5,13,10,2)},
                    {LocalDateTime.of(2004,5,24,8,3), 12.782709, LocalDateTime.of(2004,6,10,14,18)},
                    {LocalDateTime.of(2004,5,24,7,3), 8.276628, LocalDateTime.of(2004,6,4,10,12)},
            };

            for (Object[] testCase : testCases) {
                LocalDateTime start = (LocalDateTime) testCase[0];
                double estimate = (double) testCase[1];
                LocalDateTime expected = (LocalDateTime) testCase[2];

                LocalDateTime actual = service.calculateEndDate(start, estimate, mockSettings);
                assertEquals(expected, actual, "Failed for start=" + start + ", estimate=" + estimate);
            }
        }
    }
}
