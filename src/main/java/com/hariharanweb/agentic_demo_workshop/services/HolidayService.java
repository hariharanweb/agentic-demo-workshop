package com.hariharanweb.agentic_demo_workshop.services;

import com.hariharanweb.agentic_demo_workshop.dto.Holiday;
import com.hariharanweb.agentic_demo_workshop.dto.HolidayType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HolidayService {
    private static final Logger logger = LoggerFactory.getLogger(HolidayService.class);
    private final List<Holiday> holidays;

    public HolidayService() {
        holidays = new ArrayList<>();

        holidays.add(new Holiday("Republic Day", "26 January", HolidayType.PUBLIC));
        holidays.add(new Holiday("May Day", "1 May", HolidayType.PUBLIC));
        holidays.add(new Holiday("Independence Day", "15 August", HolidayType.PUBLIC));
        holidays.add(new Holiday("Gandhi Jayanthi", "2 October", HolidayType.PUBLIC));
        holidays.add(new Holiday("Kannada Rajyotsava", "1 November", HolidayType.PUBLIC));
        holidays.add(new Holiday("New year", "1 January", HolidayType.PUBLIC));
        holidays.add(new Holiday("Diwali", "20 October", HolidayType.PUBLIC));
        holidays.add(new Holiday("Ganesh Chaturti", "27 August", HolidayType.PUBLIC));
        holidays.add(new Holiday("Christmas", "25 December", HolidayType.PUBLIC));

        holidays.add(new Holiday("Sankranti", "14 January", HolidayType.OPTIONAL));
        holidays.add(new Holiday("Holi", "14 March", HolidayType.OPTIONAL));
        holidays.add(new Holiday("Good Friday", "18 April", HolidayType.OPTIONAL));
        holidays.add(new Holiday("Onam", "3 September", HolidayType.OPTIONAL));
        holidays.add(new Holiday("Ayudha Pooja", "1 October", HolidayType.OPTIONAL));
        holidays.add(new Holiday("Onam", "3 September", HolidayType.OPTIONAL));
    }

//    @Tool(name = "get_holiday_list", description = "Gets a list of holidays both optional and public")
    public List<Holiday> getHolidayList() {
        logger.info("Getting all holiday list");
        return holidays;
    }

//    @Tool(name = "get_holiday_list_given_type", description = "Gets a list of holidays given the type of holiday")
    public List<Holiday> getHolidays(HolidayType holidayType) {
        logger.info("Called with holiday type "+holidayType);
        return holidays.stream().filter(holiday -> holidayType.equals(holiday.type())).collect(Collectors.toList());
    }

//    @Tool(name = "get_holiday_list_given_name", description = "Gets a list of holidays given the name of holiday")
    public Holiday getHoliday(String name) {
        logger.info("Called with holiday name "+name);
        return holidays.stream()
                .filter(holiday -> name.equalsIgnoreCase(holiday.name()))
                .findFirst().orElse(null);
    }
}


