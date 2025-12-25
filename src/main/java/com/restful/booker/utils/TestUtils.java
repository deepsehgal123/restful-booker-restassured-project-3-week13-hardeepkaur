package com.restful.booker.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;



    public class TestUtils {
        private static final Random random = new Random();
        private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        public static String getRandomValue() {
            Random random = new Random();
            int randomInt = random.nextInt(100000);
            return Integer.toString(randomInt);
        }


        // Generate random check-in date
        public static String getRandomCheckInDate() {
            int daysBack = random.nextInt(5); // today or last 5 days
            LocalDate checkInDate = LocalDate.now().minusDays(daysBack);
            return checkInDate.format(FORMATTER);
        }

        // Generate random check-out date (after check-in)
        public static String getRandomCheckOutDate(String checkInDate) {
            LocalDate inDate = LocalDate.parse(checkInDate, FORMATTER);
            int stayDays = 1 + random.nextInt(3); // 1–3 days
            LocalDate checkOutDate = inDate.plusDays(stayDays);
            return checkOutDate.format(FORMATTER);
        }
    }

