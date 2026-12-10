package com.akr.mokujin.core.stdlib;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class DateTimeExample {

    public static void example() {
        log.info("--- RUNNING DATETIME EXAMPLES ---");

        // LocalDate: date without time
        showLocalDateExample();

        // LocalTime: time without date
        showLocalTimeExample();

        // LocalDateTime: date and time without timezone
        showLocalDateTimeExample();

        // Date formatting and parsing
        showFormattingAndParsingExample();

        // Period: difference between dates
        showPeriodExample();

        // Duration: difference between times
        showDurationExample();

        // Instant: UTC timestamp
        showInstantExample();

        // ZonedDateTime: date and time with timezone
        showZonedDateTimeExample();

        // Date calculations
        showDateCalculationExample();

        // Date comparison
        showDateComparisonExample();

        // ChronoUnit
        showChronoUnitExample();
    }

    static void showLocalDateExample() {
        final LocalDate today = LocalDate.now();

        final LocalDate customDate = LocalDate.of(
                2026,
                Month.DECEMBER,
                25
        );

        log.info("Today: {}", today);
        log.info("Custom date: {}", customDate);
        log.info("Year: {}", today.getYear());
        log.info("Month: {}", today.getMonth());
        log.info("Day: {}", today.getDayOfMonth());
        log.info("Day of week: {}", today.getDayOfWeek());
    }

    static void showLocalTimeExample() {
        final LocalTime currentTime = LocalTime.now();
        final LocalTime meetingTime = LocalTime.of(14, 30);

        log.info("Current time: {}", currentTime);
        log.info("Meeting time: {}", meetingTime);
        log.info("Hour: {}", currentTime.getHour());
        log.info("Minute: {}", currentTime.getMinute());
    }

    static void showLocalDateTimeExample() {
        final LocalDateTime now = LocalDateTime.now();

        final LocalDateTime appointment = LocalDateTime.of(
                2026,
                Month.AUGUST,
                10,
                15,
                30
        );

        log.info("Current date and time: {}", now);
        log.info("Appointment: {}", appointment);
    }

    static void showFormattingAndParsingExample() {
        final LocalDateTime dateTime = LocalDateTime.of(
                2026,
                Month.JULY,
                14,
                21,
                30
        );

        final DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        final String formattedDate = dateTime.format(formatter);

        final LocalDateTime parsedDate =
                LocalDateTime.parse(formattedDate, formatter);

        log.info("Formatted date: {}", formattedDate);
        log.info("Parsed date: {}", parsedDate);
    }

    static void showPeriodExample() {
        final LocalDate startDate = LocalDate.of(2020, 1, 1);
        final LocalDate endDate = LocalDate.of(2026, 7, 14);

        final Period period = Period.between(startDate, endDate);

        log.info(
                "Period: {} years, {} months and {} days",
                period.getYears(),
                period.getMonths(),
                period.getDays()
        );
    }

    static void showDurationExample() {
        final LocalTime startTime = LocalTime.of(9, 0);
        final LocalTime endTime = LocalTime.of(17, 30);

        final Duration duration = Duration.between(startTime, endTime);

        log.info("Duration in hours: {}", duration.toHours());
        log.info("Duration in minutes: {}", duration.toMinutes());
    }

    static void showInstantExample() {
        final Instant now = Instant.now();

        final Instant oneHourLater = now.plus(
                1,
                ChronoUnit.HOURS
        );

        log.info("Current instant: {}", now);
        log.info("One hour later: {}", oneHourLater);
    }

    static void showZonedDateTimeExample() {
        final ZoneId saoPauloZone = ZoneId.of("America/Sao_Paulo");
        final ZoneId tokyoZone = ZoneId.of("Asia/Tokyo");

        final ZonedDateTime saoPauloTime =
                ZonedDateTime.now(saoPauloZone);

        final ZonedDateTime tokyoTime =
                saoPauloTime.withZoneSameInstant(tokyoZone);

        log.info("São Paulo time: {}", saoPauloTime);
        log.info("Tokyo time: {}", tokyoTime);
    }

    static void showDateCalculationExample() {
        final LocalDate today = LocalDate.now();

        final LocalDate nextWeek = today.plusWeeks(1);
        final LocalDate previousMonth = today.minusMonths(1);
        final LocalDate nextYear = today.plusYears(1);

        log.info("Today: {}", today);
        log.info("Next week: {}", nextWeek);
        log.info("Previous month: {}", previousMonth);
        log.info("Next year: {}", nextYear);
    }

    static void showDateComparisonExample() {
        final LocalDate today = LocalDate.now();
        final LocalDate deadline = today.plusDays(10);

        log.info("Is deadline after today: {}", deadline.isAfter(today));
        log.info("Is deadline before today: {}", deadline.isBefore(today));
        log.info("Are dates equal: {}", deadline.isEqual(today));
    }

    static void showChronoUnitExample() {
        final LocalDate startDate = LocalDate.of(2026, 1, 1);
        final LocalDate endDate = LocalDate.of(2026, 7, 14);

        final long daysBetween =
                ChronoUnit.DAYS.between(startDate, endDate);

        final long monthsBetween =
                ChronoUnit.MONTHS.between(startDate, endDate);

        log.info("Days between dates: {}", daysBetween);
        log.info("Complete months between dates: {}", monthsBetween);
    }
}