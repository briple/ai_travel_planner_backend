package com.lll.travelplanner.vo;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import org.hibernate.query.sql.internal.ParameterRecognizerImpl;

import java.util.List;

@Data
public class TravelPlanVo {
    private Long planId;
    private LocalDateTime timestamp;
    private String status;
    private String destination;
    private int duration;
    private int budget;
    private int people;
    private List<String> preferences;

    @JsonProperty("departure_date")
    private String departureDate;

    private List<DayPlan> days;

    @JsonProperty("travel_tips")
    private List<String> travelTips;

    // --- 嵌套类必须是 static，否则 Jackson 无法反序列化 ---
    @Data
    public static class DayPlan {
        private int day;
        private String date; // "YYYY-MM-DD"

        @JsonProperty("weather_summary")
        private String weatherSummary;

        private List<Activity> activities;
    }

    @Data
    public static class Activity {
        private String time;      // "HH:mm"
        private String title;
        private String location;
        private String desc;
        private String type;      // "餐饮", "景点", etc.

        @JsonProperty("from_location")
        private String fromLocation;

        @JsonProperty("to_location")
        private String toLocation;

        private String transport;

        @JsonProperty("duration_minutes")
        private Integer durationMinutes;

        private int price;
    }
}
