package com.example.android_globalize.utils;

import android.content.Context;
import java.text.NumberFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Currency;
import java.util.Locale;

public class LocaleFormatUtils {

    /**
     * 获取当前 Context 实际生效的 Locale
     */
    public static Locale getCurrentLocale(Context context) {
        return context.getResources().getConfiguration().getLocales().get(0);
    }

    /**
     * 本地化日期与时区展示
     * 例如：传入同一时间戳，中文显示 "2026年12月6日 21:30:00"，美式英文显示 "Dec 6, 2026, 9:30:00 PM"
     */
    public static String formatDateTime(Context context, long epochMillis, String targetZoneId) {
        Locale locale = getCurrentLocale(context);
        ZoneId zoneId = ZoneId.of(targetZoneId); // 例如 "Asia/Shanghai", "America/New_York", "Asia/Tokyo"
        ZonedDateTime zonedDateTime = Instant.ofEpochMilli(epochMillis).atZone(zoneId);

        DateTimeFormatter formatter = DateTimeFormatter
                .ofLocalizedDateTime(FormatStyle.MEDIUM)
                .withLocale(locale);
        return zonedDateTime.format(formatter);
    }

    /**
     * 本地化货币展示
     * @param amount 金额
     * @param currencyCode ISO 4217 货币代码，如 "CNY", "USD", "JPY", "SAR"
     */
    public static String formatCurrency(Context context, double amount, String currencyCode) {
        Locale locale = getCurrentLocale(context);
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(locale);
        currencyFormat.setCurrency(Currency.getInstance(currencyCode));
        return currencyFormat.format(amount);
    }
}