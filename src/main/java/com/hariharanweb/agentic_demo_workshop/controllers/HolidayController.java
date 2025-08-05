package com.hariharanweb.agentic_demo_workshop.controllers;

import com.hariharanweb.agentic_demo_workshop.dto.Holiday;
import com.hariharanweb.agentic_demo_workshop.dto.HolidayType;
import com.hariharanweb.agentic_demo_workshop.services.HolidayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/holidays")
public class HolidayController {

    @Autowired
    private HolidayService holidayService;

    @GetMapping
    public List<Holiday> getHolidays(@RequestParam(required = false) String type) {
        if (type == null)
            return holidayService.getHolidayList();
        else
            return holidayService.getHolidays(HolidayType.valueOf(type.toUpperCase()));
    }
}
