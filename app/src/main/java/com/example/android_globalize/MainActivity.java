package com.example.android_globalize;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.android_globalize.utils.LanguageManager;
import com.example.android_globalize.utils.LocaleFormatUtils;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bindLocalizedData();
        setupLanguageButtons();
    }

    private void bindLocalizedData() {
        TextView tvPrice = findViewById(R.id.tvPrice);
        TextView tvShipTime = findViewById(R.id.tvShipTime);

        String lang = LocaleFormatUtils.getCurrentLocale(this).getLanguage();
        String currencyCode;
        String zoneId;
        double price;

        // 模拟不同地区的货币与时区映射
        switch (lang) {
            case "en":
                currencyCode = "USD";
                zoneId = "America/New_York";
                price = 199.99;
                break;
            case "ja":
                currencyCode = "JPY";
                zoneId = "Asia/Tokyo";
                price = 29800;
                break;
            case "ar":
                currencyCode = "SAR";
                zoneId = "Asia/Riyadh";
                price = 749.50;
                break;
            default:
                currencyCode = "CNY";
                zoneId = "Asia/Shanghai";
                price = 1399.00;
                break;
        }

        String formattedPrice = LocaleFormatUtils.formatCurrency(this, price, currencyCode);
        String formattedTime = LocaleFormatUtils.formatDateTime(this, System.currentTimeMillis(), zoneId);

        tvPrice.setText(getString(R.string.label_price, formattedPrice));
        tvShipTime.setText(getString(R.string.label_ship_time, formattedTime));
    }

    private void setupLanguageButtons() {
        findViewById(R.id.btnZh).setOnClickListener(v -> LanguageManager.setAppLanguage("zh-CN"));
        findViewById(R.id.btnEn).setOnClickListener(v -> LanguageManager.setAppLanguage("en"));
        findViewById(R.id.btnJa).setOnClickListener(v -> LanguageManager.setAppLanguage("ja"));
        findViewById(R.id.btnAr).setOnClickListener(v -> LanguageManager.setAppLanguage("ar"));
    }
}