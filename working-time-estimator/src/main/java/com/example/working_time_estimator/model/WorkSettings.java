package com.example.working_time_estimator.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
@Document(collection = "settings")
public class WorkSettings {

    @Id
    private String id;

    private LocalTime workStart;
    private LocalTime workEnd;

    private List<RecurringHoliday> recurringHolidays;
    private List<LocalDate> oneTimeHolidays;
}
