# Crypto Recovery (DEMO) — Native Android Project

Повноцінний нативний Android-проєкт на **Kotlin + Jetpack Compose** (без WebView).

## Можливості
- Темна тема `#05030A`, неоново-фіолетовий акцент `#762BFF`, зелені індикатори `#22C55E`.
- 4 робочі вкладки з Navigation Compose: **Головна**, **Історія**, **Підтримка**, **Профіль**.
- Збереження стану та налаштувань між запусками через `SharedPreferences` + `kotlinx.serialization`.
- Готовий інтерфейс `CryptoRecoveryApiService` (Retrofit) для майбутнього підключення сервера.
- Усі баланси, доходи, перевірки та операції позначені як **DEMO**. Додаток не запитує паролі, seed-фрази або приватні ключі.

## Як зібрати підписаний APK
1. Відкрийте папку проєкту в **Android Studio Ladybug+**.
2. Дочекайтесь синхронізації Gradle (JDK 17, compileSdk 35).
3. Для підписаного APK:
   - Скопіюйте `keystore.properties.example` → `keystore.properties` та вкажіть свій keystore.
   - Або оберіть **Build → Generate Signed App Bundle / APK → APK**.
   - Або виконайте `./gradlew assembleRelease` (після налаштування Gradle wrapper або встановленого Gradle 8.9).
4. Також у проєкті є `.github/workflows/build-apk.yml` для автоматичної збірки APK у GitHub Actions.
