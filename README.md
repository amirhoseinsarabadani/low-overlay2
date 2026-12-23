# Low Overlay (Forge, client side)

آتش روی صفحه، سپر و توتم پایین‌تر دیده می‌شوند. بافت زیر آب، کدوحلوایی و یخ‌زدگی پودر برف برداشته می‌شود.

## ساختن فایل‌های jar با GitHub (بدون نصب چیزی)
1. در github.com یک repository جدید بسازید.
2. محتویات این پوشه (نه خود فایل zip) را آپلود کنید: Add file > Upload files.
3. اگر پوشه `.github` آپلود نشد: Add file > Create new file، اسم را `.github/workflows/build.yml` بگذارید و متن همان فایل را داخلش کپی کنید.
4. تب Actions > Build mods. بعد از تمام شدن، فایل‌ها پایین صفحه در بخش Artifacts هستند.
5. اگر ورژنی قرمز شد، متن خطای آن را برای Claude بفرستید.

## ساختن روی کامپیوتر
در پوشه همان ورژن `gradle build` بزنید. JDK و Gradle لازم برای هر ورژن در `.github/workflows/build.yml` نوشته شده.

## تنظیمات
فایل `config/lowoverlay-client.toml` (بعد از اولین اجرا ساخته می‌شود):

| گزینه | پیش‌فرض | معنی |
|---|---|---|
| fireOffset | 0.30 | پایین آمدن آتش |
| shieldOffset | 0.20 | پایین آمدن سپر |
| totemOffset | 0.20 | پایین آمدن توتم در دست |
| hideWaterOverlay | true | حذف بافت زیر آب |

عدد بزرگ‌تر یعنی پایین‌تر. 0 یعنی مثل بازی اصلی.
