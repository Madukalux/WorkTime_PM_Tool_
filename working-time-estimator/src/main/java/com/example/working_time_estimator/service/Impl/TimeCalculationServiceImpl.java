package com.example.working_time_estimator.service.Impl;

import com.example.working_time_estimator.model.WorkSettings;
import com.example.working_time_estimator.service.TimeCalculationService;
import com.example.working_time_estimator.util.TimeCalculationUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Service
public class TimeCalculationServiceImpl implements TimeCalculationService {

    @Override
    public LocalDateTime calculateEndDate(
            LocalDateTime start,
            double estimateDays,
            WorkSettings settings
    ) {

        long workMinutesPerDay = ChronoUnit.MINUTES.between(
                settings.getWorkStart(),
                settings.getWorkEnd()
        );

        long remainingMinutes = Math.round(
                Math.abs(estimateDays) * workMinutesPerDay
        );

        int direction = estimateDays >= 0 ? 1 : -1;

        LocalDateTime current = adjustToWorkingTime(start, direction, settings);

        while (remainingMinutes > 0) {
            current = current.plusMinutes(direction);

            if (isValidWorkingMinute(current, settings)) {
                remainingMinutes--;
            }
        }

        return current;
    }

    private boolean isValidWorkingMinute(LocalDateTime dt, WorkSettings settings) {
        return TimeCalculationUtil.isWorkingDay(dt.toLocalDate(), settings)
                && TimeCalculationUtil.isWithinWorkingHours(dt, settings);
    }

    private LocalDateTime adjustToWorkingTime(
            LocalDateTime dt,
            int direction,
            WorkSettings settings
    ) {

        while (!TimeCalculationUtil.isWorkingDay(dt.toLocalDate(), settings)) {
            dt = dt.plusDays(direction);
            dt = dt.with(
                    direction > 0 ? settings.getWorkStart() : settings.getWorkEnd()
            );
        }

        if (!TimeCalculationUtil.isWithinWorkingHours(dt, settings)) {
            dt = dt.with(
                    direction > 0 ? settings.getWorkStart() : settings.getWorkEnd()
            );
        }

        return dt;
    }
}