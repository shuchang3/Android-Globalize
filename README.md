\# 🌍 Android-I18n-Kit



\[English](#english) | \[中文说明](#中文说明)



!\[Android](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android\&logoColor=white)

!\[Language](https://img.shields.io/badge/Language-Java-ED8B00?logo=openjdk\&logoColor=white)

!\[Python](https://img.shields.io/badge/Script-Python\_3-3776AB?logo=python\&logoColor=white)

!\[License](https://img.shields.io/badge/License-MIT-blue.svg)



\---



\## <a id="english"></a>📖 English



\*\*Android-I18n-Kit\*\* is a lightweight, production-ready Android (Java) starter project demonstrating essential \*\*Internationalization (i18n)\*\*, \*\*Localization (l10n)\*\*, and \*\*Engineering Automation\*\* practices for global mobile apps.



\### ✨ Key Features



1\. \*\*Dynamic In-App Language Switching \& RTL Mirroring\*\*

&#x20;  - Built on AndroidX's official `AppCompatDelegate.setApplicationLocales()` API (compatible with Android 13+ Per-App Language Preferences and backward-compatible via `AppLocalesMetadataHolderService`).

&#x20;  - Supports \*\*Chinese (`zh-CN`)\*\*, \*\*English (`en`)\*\*, \*\*Japanese (`ja`)\*\*, and \*\*Arabic (`ar`)\*\* with seamless Activity recreation.

&#x20;  - Full \*\*Right-to-Left (RTL)\*\* layout mirroring using `Start`/`End` constraints and `autoMirrored` vector drawables.



2\. \*\*Region-Aware Date, Timezone \& Currency Formatting\*\*

&#x20;  - Uses modern `java.time` (`ZonedDateTime`, `DateTimeFormatter`) and `java.text.NumberFormat` instead of hardcoded patterns.

&#x20;  - Automatically adapts date styles, timezone offsets, currency symbols, and Eastern Arabic numerals based on the active `Locale`.



3\. \*\*Automated String Validation Script (CI-Ready)\*\*

&#x20;  - Includes a zero-dependency Python script (`scripts/check\_strings.py`) to detect \*\*missing translation keys\*\*, \*\*unused keys\*\*, and \*\*mismatched format placeholders\*\* (e.g., `%1$s`, `%d`) across all `values-xx/strings.xml` files—preventing runtime `IllegalFormatException` crashes.



\### 📸 Preview



> 💡 \*Tip: Record a 5-second GIF showing language switching from English to Arabic (RTL flip) and place it here.\*



| English (`en`) | Arabic RTL (`ar`) |

| :---: | :---: |

| <img src="docs/preview\_en.png" width="260" alt="English Preview"/> | <img src="docs/preview\_ar.png" width="260" alt="Arabic RTL Preview"/> |



\### 📂 Project Structure



```text

Android-I18n-Kit/

├── app/src/main/

│   ├── java/com/example/i18nkit/

│   │   ├── utils/

│   │   │   ├── LanguageManager.java       # AppCompatDelegate locale management

│   │   │   └── LocaleFormatUtils.java     # java.time \& NumberFormat helpers

│   │   └── MainActivity.java              # Interactive demo UI

│   └── res/

│       ├── values/strings.xml             # Base strings (Chinese)

│       ├── values-en/strings.xml          # English

│       ├── values-ja/strings.xml          # Japanese

│       └── values-ar/strings.xml          # Arabic (RTL)

└── scripts/

&#x20;   └── check\_strings.py                   # Python i18n consistency validator

🚀 Quick Start

Clone the repository

git clone [https://github.com/your-username/Android-I18n-Kit.git](https://github.com/your-username/Android-I18n-Kit.git)
Run the Android Demo
Open the project in Android Studio and run on an emulator or physical device (API 24+).

Run the i18n Validation Script

python3 scripts/check_strings.py

📄 License

This project is licensed under the MIT License.


---

### 💡 提交前的两个小贴士
1. **截图占位符**：模板里的 `docs/preview_en.png` 和 `docs/preview_ar.png` 是预留的展示位。等你的 Demo 跑起来后，在模拟器里分别切到英文和阿拉伯语截两张图放进仓库的 `docs/` 目录（或者录一张动图替换），README 的视觉完整度会直接拉满。
2. **仓库地址替换**：记得把模板中的 `your-username` 替换成你自己的 GitHub 用户名。

