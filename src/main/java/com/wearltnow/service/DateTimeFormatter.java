package com.wearltnow.service;

import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class DateTimeFormatter {
    Map<Long, Function<Instant, String>> strategyMap = new LinkedHashMap<>();

    public DateTimeFormatter() {
        strategyMap.put(60L, this::formatInSecond);
        strategyMap.put(3600L, this::formatInMinute);
        strategyMap.put(86400L, this::formatInHour);
        strategyMap.put(Long.MAX_VALUE, this::formatInDate);
    }

    private String formatInSecond(Instant instant){
        long elapSeconds = ChronoUnit.SECONDS.between(instant, Instant.now());
        return elapSeconds + " seconds";
    }
    private String formatInMinute(Instant instant){
        long elapseMinutes = ChronoUnit.MINUTES.between(instant, Instant.now());
        return elapseMinutes  + " minutes";
    }
    private String formatInHour(Instant instant){
        long elapseHours = ChronoUnit.HOURS.between(instant, Instant.now());
        return elapseHours + " hours";
    }
    private String formatInDate(Instant instant){
        LocalDateTime localDateTime = instant.atZone(ZoneId.systemDefault()).toLocalDateTime();
        java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ISO_DATE;
        return localDateTime.format(formatter);
    }
    public String format(Instant instant) {
        long elapSeconds = ChronoUnit.SECONDS.between(instant, Instant.now());
        var stategy = strategyMap.entrySet()
                .stream()
                .filter(longFunctionEntry ->  elapSeconds < longFunctionEntry.getKey())
                .findFirst().get();
        return stategy.getValue().apply(instant);
    }
}
