package com.sqx.travel.tour.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2024/8/12
 */
public class TravelDateUtil {

    /**
     * 结束时间是否早于开始时间
     * @param startTime
     * @param endTime
     * @return
     */
    public static boolean checkEndTimeEarlierThanStartTime(LocalDateTime startTime, LocalDateTime endTime) {
        return endTime.isBefore(startTime);
    }

    /**
     * 时间是否早于当前时间
     * @param dateTime
     * @return
     */
    public static boolean checkTimeEarlierThanNow(LocalDateTime dateTime) {
        return dateTime.isBefore(LocalDateTime.now());
    }
}
