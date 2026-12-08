# 🌍 Android-I18n-Kit

[English](#english) · [中文说明](#中文说明)

![Android](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white)
![Java](https://img.shields.io/badge/Language-Java-ED8B00?logo=openjdk&logoColor=white)
![Python](https://img.shields.io/badge/Script-Python_3-3776AB?logo=python&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-blue.svg)

---

## English

**Android-I18n-Kit** is a lightweight Android starter project written in Java, demonstrating internationalization (i18n), localization (l10n), and engineering automation practices for global mobile apps.

### ✨ Features

#### 1. In-app language switching and RTL support

- Switch languages using AndroidX's official `AppCompatDelegate.setApplicationLocales()` API.
- Support Android 13+ per-app language preferences, with backward compatibility through `AppLocalesMetadataHolderService`.
- Apply language changes through Activity recreation.
- Mirror right-to-left (RTL) layouts using `start` / `end` constraints and `autoMirrored` vector drawables.

| Language | Locale | Layout direction |
| --- | --- | --- |
| Simplified Chinese | `zh-CN` | LTR |
| English | `en` | LTR |
| Japanese | `ja` | LTR |
| Arabic | `ar` | RTL |

#### 2. Localized date, time zone, and currency formatting

- Use `java.time` (`ZonedDateTime`, `DateTimeFormatter`) for date and time formatting.
- Use `java.text.NumberFormat` for locale-aware number and currency formatting.
- Demonstrate localized date styles, time zone offsets, currency symbols, and Eastern Arabic numerals without hardcoded formatting patterns.

#### 3. Automated string resource validation

The zero-dependency Python script, `scripts/check_strings.py`, checks translation resources for:

- Missing translation keys.
- Unused keys.
- Mismatched format placeholders, such as `%1$s` and `%d`.

The script is designed for CI integration and helps prevent runtime `IllegalFormatException` errors caused by inconsistent format placeholders.

<!--
Preview section: uncomment after adding the screenshots to docs/.

### 📸 Preview

| English (en) | Arabic (ar, RTL) |
| :---: | :---: |
| <img src="docs/preview_en.png" width="260" alt="English preview"> | <img src="docs/preview_ar.png" width="260" alt="Arabic RTL preview"> |

Alternatively, replace the screenshots with a GIF demonstrating language switching.
-->

### 📂 Project structure

```text
Android-I18n-Kit/
├── app/src/main/
│   ├── java/com/example/i18nkit/
│   │   ├── utils/
│   │   │   ├── LanguageManager.java     # Locale management
│   │   │   └── LocaleFormatUtils.java   # Date and currency formatting
│   │   └── MainActivity.java           # Interactive demo UI
│   └── res/
│       ├── values/strings.xml           # Base strings (Chinese)
│       ├── values-en/strings.xml        # English
│       ├── values-ja/strings.xml        # Japanese
│       └── values-ar/strings.xml        # Arabic (RTL)
└── scripts/
    └── check_strings.py                 # String resource validator
```

### 🚀 Quick start

**Requirements:** Android Studio, an Android device or emulator (API 24+), and Python 3 for string resource validation.

#### 1. Clone the repository

```bash
git clone https://github.com/your-username/Android-I18n-Kit.git
cd Android-I18n-Kit
```

#### 2. Run the Android demo

Open the project in Android Studio, then build and run it on an emulator or a physical device.

#### 3. Run the string resource validator

From the project root, run:

```bash
python3 scripts/check_strings.py
```

### 📄 License

This project is licensed under the MIT License.

---

## 中文说明

**Android-I18n-Kit** 是一个基于 Java 的轻量级 Android 示例工程，旨在展示面向全球化移动应用的国际化（i18n）、本地化（l10n）和工程自动化实践。

### ✨ 核心功能

#### 1. 应用内动态切换语言与 RTL 布局适配

- 使用 AndroidX 官方 API `AppCompatDelegate.setApplicationLocales()` 实现应用内语言切换。
- 支持 Android 13+ 应用独立语言设置，并通过 `AppLocalesMetadataHolderService` 兼容低版本 Android。
- 通过 Activity 重建应用新的语言设置。
- 使用 `start` / `end` 约束及 `autoMirrored` 矢量图标，实现从右向左（RTL）的布局镜像。

| 支持语言 | Locale | 布局方向 |
| --- | --- | --- |
| 简体中文 | `zh-CN` | 从左向右（LTR） |
| 英语 | `en` | 从左向右（LTR） |
| 日语 | `ja` | 从左向右（LTR） |
| 阿拉伯语 | `ar` | 从右向左（RTL） |

#### 2. 日期、时区与货币本地化

- 使用 `java.time`（`ZonedDateTime`、`DateTimeFormatter`）处理日期和时间格式。
- 使用 `java.text.NumberFormat` 实现数字与货币的本地化格式化。
- 展示不同地区的日期格式、时区偏移、货币符号及东阿拉伯数字，避免硬编码格式。

#### 3. 字符串资源自动化校验

项目提供无第三方依赖的 Python 脚本 `scripts/check_strings.py`，用于检查翻译资源中的：

- 缺失的翻译键（Missing Keys）。
- 未使用的键（Unused Keys）。
- 不一致的格式化占位符（例如 `%1$s`、`%d`）。

脚本可集成到 CI 流程中，帮助提前发现翻译资源问题，降低格式化占位符不一致导致 `IllegalFormatException` 的风险。

### 📂 项目结构

参见英文部分的[项目结构](#-project-structure)。

主要模块：

| 文件 | 用途 |
| --- | --- |
| `LanguageManager.java` | 应用语言管理 |
| `LocaleFormatUtils.java` | 日期、时间与货币格式化 |
| `MainActivity.java` | 交互式功能演示 |
| `res/values*/strings.xml` | 多语言字符串资源 |
| `scripts/check_strings.py` | 字符串资源一致性校验 |

### 🚀 快速开始

**环境要求：** Android Studio、Android 模拟器或真机（API 24+），以及用于运行校验脚本的 Python 3。

#### 1. 克隆仓库

```bash
git clone https://github.com/your-username/Android-I18n-Kit.git
cd Android-I18n-Kit
```

#### 2. 运行 Android 示例

使用 Android Studio 打开项目，构建并运行至模拟器或真机。

#### 3. 执行国际化资源校验

在项目根目录执行：

```bash
python3 scripts/check_strings.py
```

### 📄 开源协议

本项目采用 MIT License 开源协议。

<!--
发布前：
1. 将克隆命令中的 your-username 替换为实际 GitHub 用户名（中英文两处）。
2. 将英文与阿拉伯语截图放入 docs/ 目录，并取消 Preview 区块的注释。
-->
